package mission1;

/**
 * Represents a playing card with a face and a suit.
 */
public class Card {

    public static final String[] FACES = { "Ace", "Deuce", "Three", "Four", "Five", "Six",
        "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King" };
    public static final String[] SUITS = { "Hearts", "Diamonds", "Clubs", "Spades" };


    private final int face;
    private final String suit;

    /**
     * Creates a card with the given face and suit.
     *
     * @param cardFace index of the face in FACES
     * @param cardSuit suit of the card
     */
    public Card(int cardFace, String cardSuit) {
        this.face = cardFace;
        this.suit = cardSuit;
    }

    /**
     * Compares this card's face with another card's face.
     * The suits are ignored.
     *
     * @param card card to compare with
     * @return GREATER, EQUAL or SMALLER
     */
    public Compare compare(Card card) {
        if (this.face > card.face) {
            return Compare.GREATER;
        }
        if (this.face == card.face) {
            return Compare.EQUAL;
        }
        return Compare.SMALLER;
    }

    /**
     * @return the card's name and suit
     */
    public String toString() {
        return FACES[face] + " of " + suit;
    }

}