package mission1;

import java.security.SecureRandom;
import java.util.ArrayList;

/**
 * Represents a deck of cards. Cards are dealt from the top
 * and added to the bottom of the deck.
 */
public class DeckOfCards
{
    public static final int NUMBER_OF_CARDS_IN_SUIT = 13;
    public static final int NUMBER_OF_CARDS = NUMBER_OF_CARDS_IN_SUIT * Card.SUITS.length;
    public static final int TOP_CARD_INDEX = 0;
    private static final SecureRandom RANDOM_NUMBERS = new SecureRandom();

    private final ArrayList<Card> deck;

    /**
     * Creates an empty deck.
     */
    public DeckOfCards() {
        this.deck = new ArrayList<Card>(NUMBER_OF_CARDS);
    }

    /**
     * Adds all 52 cards to the deck in order.
     */
    public void buildFullDeck() {
        // populate deck with Card objects
        for (int count = 0; count < NUMBER_OF_CARDS; count++) {
            deck.add(new Card(count % NUMBER_OF_CARDS_IN_SUIT, Card.SUITS[count / NUMBER_OF_CARDS_IN_SUIT]));
        }
    }

    /**
     * Shuffles the deck by swapping each card with a random position.
     */
    public void shuffle()
    {
        // for each Card, pick another random Card (0-51) and swap them
        for (int first = 0; first < deck.size(); first++)
        {
            // select a random position in the deck
            int second = RANDOM_NUMBERS.nextInt(deck.size());

            // swap current Card with randomly selected Card
            Card temp = deck.get(first);
            deck.set(first, deck.get(second));
            deck.set(second, temp);
        }
    }

    /**
     * Adds a card to the bottom of the deck.
     *
     * @param card card to add
     */
    public void insertCard(Card card) {
        deck.add(card);
    }

    /**
     * @return the top card, or null if the deck is empty
     */
    public Card dealCard()
    {
        // determine whether Cards remain to be dealt
        if (isEmpty()) {
            return null; // return null to indicate that all Cards were dealt
        }
        return deck.remove(TOP_CARD_INDEX);
    }

    /**
     * @return if the deck is empty
     */
    public boolean isEmpty() {
        return deck.isEmpty();
    }

    /**
     * @return the amount of cards in the deck
     */
    public int size() {
        return deck.size();
    }

}