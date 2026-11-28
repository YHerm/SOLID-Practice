package mission1;

import javax.swing.*;
import java.util.ArrayList;

/**
 * Runs the card game "War" between two players and displays it in dialog boxes.
 */
public class Main {

    public static final int PLAYER_1_ID = 1;
    public static final int PLAYER_2_ID = 2;
    private static final int NO_WINNER = 0; // marks that the current round is not decided yet
    private static final int NUMBER_OF_PLAYERS = 2;
    private static final int DECK_TOP_INDEX = 0;

    public static final int CARDS_IN_WAR = 3; // cards each player puts on the table in a war
    public static final int HIDDEN_CARDS_IN_WAR = CARDS_IN_WAR - 1; // all but the last (compared) card in war
    public static final int CARDS_IN_GAME_DECK = DeckOfCards.NUMBER_OF_CARDS / NUMBER_OF_PLAYERS;

    /**
     * Runs the card game "War" between two players and displays it in dialog boxes. Then shows the winner.
     */
    public static void main(String[] args) {
        // Initialization: deck1 starts as a full shuffled deck
        DeckOfCards deck1 = new DeckOfCards();
        deck1.buildFullDeck();
        deck1.shuffle();

        // Deal half of the cards from deck1 to deck2
        DeckOfCards deck2 = new DeckOfCards();
        for (int i = 0; i < CARDS_IN_GAME_DECK; i++) {
            deck2.insertCard(deck1.dealCard());
        }

        // The game continues as long as both players still have cards
        while (!deck1.isEmpty() && !deck2.isEmpty()) {
            playRound(deck1, deck2, "");
        }
        int winner = deck1.isEmpty() ? PLAYER_2_ID : PLAYER_1_ID;
        JOptionPane.showMessageDialog(null, "Winner: Player " + winner);
    }

    /**
     * Plays a round of War. If both players draw cards of equal
     * value, another round is played to decide who wins the pot.
     *
     * @param deck1 first player's deck
     * @param deck2 second player's deck
     * @param turnLog log of the current round
     * @return the ID of the player who won the round
     */
    public static int playRound(DeckOfCards deck1, DeckOfCards deck2, String turnLog) {
        ArrayList<Card> pot = new ArrayList<>(); // all the cards on the table in this round
        int winner = NO_WINNER;

        // Runs until a winner is found (a war sets the winner through the recursive call)
        while (winner == NO_WINNER) {
            Card card1 = deck1.dealCard();
            Card card2 = deck2.dealCard();
            pot.add(card1);
            pot.add(card2);
            turnLog += "Player 1 card: " + card1 + "\nPlayer 2 card: " + card2 + "\nWinner: ";

            Compare result = card1.compare(card2);

            if (result == Compare.GREATER) {
                winner = PLAYER_1_ID;
                showRound(turnLog, winner);
            }
            else if (result == Compare.SMALLER) {
                winner = PLAYER_2_ID;
                showRound(turnLog, winner);
            }
            else { // Tie - war
                turnLog += "No one, WAR!\n";

                if (deck1.size() < CARDS_IN_WAR) {
                    // Player 1 cannot complete the war, so he loses all of his remaining cards
                    winner = PLAYER_2_ID;
                    moveCards(deck1, pot);
                    showRound(turnLog, winner);
                }
                else if (deck2.size() < CARDS_IN_WAR) {
                    // Player 2 cannot complete the war, so he loses all of his remaining cards
                    winner = PLAYER_1_ID;
                    moveCards(deck2, pot);
                    showRound(turnLog, winner);
                }
                else {
                    // Each player puts hidden cards, the next cards are compared by the recursive call
                    for (int i = 0; i < HIDDEN_CARDS_IN_WAR; i++) {
                        pot.add(deck1.dealCard());
                        pot.add(deck2.dealCard());
                    }

                    winner = playRound(deck1, deck2, turnLog);
                }
            }
        }

        // The winner takes all the cards from the table and puts them at the bottom of his deck
        DeckOfCards winnerDeck = winner == PLAYER_1_ID ? deck1 : deck2;
        while (!pot.isEmpty()) {
            winnerDeck.insertCard(pot.remove(DECK_TOP_INDEX));
        }

        return winner;
    }

    /**
     * Moves all the cards of a deck to the given list, leaving the deck empty.
     *
     * @param from the deck to take the cards from
     * @param to   the list that receives the cards
     */
    public static void moveCards(DeckOfCards from, ArrayList<Card> to) {
        while (!from.isEmpty()) {
            to.add(from.dealCard());
        }
    }

    /**
     * Shows a dialog with the details of the round and the player who won it.
     *
     * @param turnLog the text describing the cards that were played
     * @param winner  the id of the player who won the cards
     */
    public static void showRound(String turnLog, int winner) {
        JOptionPane.showMessageDialog(null, turnLog + "Player " + winner);
    }

}
