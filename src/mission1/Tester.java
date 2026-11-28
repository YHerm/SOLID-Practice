package mission1;

import java.util.HashSet;

/**
 * Simple tester (no external libraries) for Card, DeckOfCards and the round logic of Main.
 * Run the main method: every failed check is printed, and a summary is shown at the end.
 */
public class Tester {

    private static final int MAX_ROUNDS = 100000; // protection against games that never end
    private static final int RANDOM_GAMES = 200;
    private static final int HEARTS = 0; // index in Card.SUITS, the tests only care about faces

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {

        testCard();
        testDeck();
        testRounds();
        testRandomGames();

        System.out.println(checks + " checks, " + failures + " failed.");
    }

    /** Tests the comparison and the text of cards. */
    private static void testCard() {
        check("Ace < King", card(0).compare(card(12)) == Compare.SMALLER);
        check("King > Ace", card(12).compare(card(0)) == Compare.GREATER);
        check("same face is EQUAL", card(5).compare(card(5)) == Compare.EQUAL);
        check("suit is ignored in compare",
            new Card(5, Card.SUITS[0]).compare(new Card(5, Card.SUITS[3])) == Compare.EQUAL);
        check("toString Ace of Hearts", new Card(0, "Hearts").toString().equals("Ace of Hearts"));
        check("toString King of Spades", new Card(12, "Spades").toString().equals("King of Spades"));
    }

    /** Tests building, dealing, inserting and shuffling a deck. */
    private static void testDeck() {
        DeckOfCards empty = new DeckOfCards();
        check("new deck is empty", empty.isEmpty() && empty.size() == 0);
        check("dealCard on empty deck returns null", empty.dealCard() == null);

        DeckOfCards full = new DeckOfCards();
        full.buildFullDeck();
        check("full deck has 52 cards", full.size() == DeckOfCards.NUMBER_OF_CARDS);
        check("full deck is not empty", !full.isEmpty());

        // The full deck is ordered: 13 faces in Hearts, then Diamonds, Clubs, Spades
        boolean orderOk = true;
        for (int i = 0; i < DeckOfCards.NUMBER_OF_CARDS; i++) {
            String expected = Card.FACES[i % DeckOfCards.NUMBER_OF_CARDS_IN_SUIT] + " of "
                + Card.SUITS[i / DeckOfCards.NUMBER_OF_CARDS_IN_SUIT];
            if (!full.dealCard().toString().equals(expected)) {
                orderOk = false;
            }
        }
        check("full deck is dealt in the right order", orderOk);
        check("deck is empty after dealing all cards", full.isEmpty());
        check("dealCard returns null after the last card", full.dealCard() == null);

        DeckOfCards deck = deckOf(1, 2);
        deck.insertCard(card(3));
        check("insertCard puts the card at the bottom", dump(deck).equals(dump(deckOf(1, 2, 3))));

        DeckOfCards unshuffled = new DeckOfCards();
        unshuffled.buildFullDeck();
        DeckOfCards shuffled = new DeckOfCards();
        shuffled.buildFullDeck();
        shuffled.shuffle();
        check("shuffle keeps 52 cards", shuffled.size() == DeckOfCards.NUMBER_OF_CARDS);
        String shuffledText = dump(shuffled);
        String unshuffledText = dump(unshuffled);
        check("shuffle changes the order", !shuffledText.equals(unshuffledText));

        DeckOfCards shuffledAgain = new DeckOfCards();
        shuffledAgain.buildFullDeck();
        shuffledAgain.shuffle();
        HashSet<String> different = new HashSet<>();
        while (!shuffledAgain.isEmpty()) {
            different.add(shuffledAgain.dealCard().toString());
        }
        check("shuffle keeps all 52 different cards", different.size() == DeckOfCards.NUMBER_OF_CARDS);
    }

    /** Tests single rounds on hand-made decks (a number is the face of a card, higher is better). */
    private static void testRounds() {
        // Simple round, player 1 wins
        DeckOfCards deck1 = deckOf(9, 0);
        DeckOfCards deck2 = deckOf(3, 0);
        int winner = Main.playRound(deck1, deck2, "");
        check("simple round: player 1 wins", winner == Main.PLAYER_1_ID);
        check("simple round: winner gets both cards at the bottom",
            dump(deck1).equals(dump(deckOf(0, 9, 3))));
        check("simple round: loser keeps the rest", dump(deck2).equals(dump(deckOf(0))));

        // Simple round, player 2 wins
        deck1 = deckOf(3, 0);
        deck2 = deckOf(9, 0);
        winner = Main.playRound(deck1, deck2, "");
        check("simple round: player 2 wins", winner == Main.PLAYER_2_ID);
        check("simple round: player 2 gets both cards", deck1.size() == 1 && deck2.size() == 3);

        // War won by player 1: tie on 5, hidden 1,2 vs 3,4, then 9 vs 3
        deck1 = deckOf(5, 1, 2, 9, 0);
        deck2 = deckOf(5, 3, 4, 3, 0);
        winner = Main.playRound(deck1, deck2, "");
        check("war: player 1 wins", winner == Main.PLAYER_1_ID);
        check("war: player 1 gets all 8 cards", deck1.size() == 9 && deck2.size() == 1);

        // War won by player 2
        deck1 = deckOf(5, 1, 2, 3, 0);
        deck2 = deckOf(5, 3, 4, 9, 0);
        winner = Main.playRound(deck1, deck2, "");
        check("war: player 2 wins", winner == Main.PLAYER_2_ID);
        check("war: player 2 gets all 8 cards", deck1.size() == 1 && deck2.size() == 9);

        // War inside a war: tie on 5, then tie on 7, then 9 vs 3
        deck1 = deckOf(5, 1, 2, 7, 1, 2, 9);
        deck2 = deckOf(5, 3, 4, 7, 3, 4, 3);
        winner = Main.playRound(deck1, deck2, "");
        check("double war: player 1 wins", winner == Main.PLAYER_1_ID);
        check("double war: player 1 gets all 14 cards", deck1.size() == 14 && deck2.isEmpty());

        // War when player 1 does not have enough cards (only 1 left after the tie)
        deck1 = deckOf(5, 1);
        deck2 = deckOf(5, 3, 4, 6, 7);
        int total = deck1.size() + deck2.size();
        winner = Main.playRound(deck1, deck2, "");
        check("short war: player 2 wins", winner == Main.PLAYER_2_ID);
        check("short war: no cards are lost", deck1.size() + deck2.size() == total);

        // War when player 2 does not have enough cards (none left after the tie)
        deck1 = deckOf(5, 3, 4, 6, 7);
        deck2 = deckOf(5);
        total = deck1.size() + deck2.size();
        winner = Main.playRound(deck1, deck2, "");
        check("short war: player 1 wins", winner == Main.PLAYER_1_ID);
        check("short war: no cards are lost (player 2 empty)",
            deck1.size() + deck2.size() == total && deck2.isEmpty());
    }

    /** Plays many full random games and checks that cards are never lost or duplicated. */
    private static void testRandomGames() {
        int finished = 0;
        int unfinished = 0;

        for (int game = 0; game < RANDOM_GAMES; game++) {
            DeckOfCards deck1 = new DeckOfCards();
            deck1.buildFullDeck();
            deck1.shuffle();
            DeckOfCards deck2 = new DeckOfCards();
            for (int i = 0; i < Main.CARDS_IN_GAME_DECK; i++) {
                deck2.insertCard(deck1.dealCard());
            }

            int rounds = 0;
            boolean ok = true;
            try {
                while (!deck1.isEmpty() && !deck2.isEmpty() && rounds < MAX_ROUNDS) {
                    Main.playRound(deck1, deck2, "");
                    rounds++;
                    if (deck1.size() + deck2.size() != DeckOfCards.NUMBER_OF_CARDS) {
                        ok = false;
                        break;
                    }
                }
            } catch (Exception e) {
                ok = false;
                System.out.println("Game " + game + " threw " + e);
            }

            check("random game " + game + ": 52 cards at every round", ok);
            if (deck1.isEmpty() || deck2.isEmpty()) {
                finished++;
            } else {
                unfinished++; // a very long game (possible cycle) - not a failure
            }
        }

        System.out.println("Random games: " + finished + " finished, " + unfinished
            + " reached the round limit");
    }

    /** Records the result of one check and prints it if it failed. */
    private static void check(String name, boolean condition) {
        checks++;
        if (!condition) {
            failures++;
            System.out.println("FAIL: " + name);
        }
    }

    /** Creates a card of the given face (index in Card.FACES) with a fixed suit. */
    private static Card card(int face) {
        return new Card(face, Card.SUITS[HEARTS]);
    }

    /** Creates a deck with the given faces, the first one is the top card. */
    private static DeckOfCards deckOf(int... faces) {
        DeckOfCards deck = new DeckOfCards();
        for (int face : faces) {
            deck.insertCard(card(face));
        }
        return deck;
    }

    /** Deals all the cards of a deck (the deck becomes empty) and returns them as text. */
    private static String dump(DeckOfCards deck) {
        StringBuilder text = new StringBuilder();
        while (!deck.isEmpty()) {
            text.append(deck.dealCard()).append(", ");
        }
        return text.toString();
    }
}