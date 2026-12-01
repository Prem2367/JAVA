class Card {

    private String rank;
    private String suit;

    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Card)) {
            return false;
        }

        Card other = (Card) obj;

        return this.rank.equals(other.rank)
                && this.suit.equals(other.suit);
    }
}


public class D26DCE160_pr3_1 {

    public static void main(String[] args) {

        Card[] cards = new Card[5];

        cards[0] = new Card("Ace", "Spades");
        cards[1] = new Card("Queen", "Hearts");
        cards[2] = new Card("King", "Diamonds");
        cards[3] = new Card("Jack", "Clubs");

        // Adding a duplicate
        Card newCard = new Card("Ace", "Spades");

        boolean duplicateFound = false;

        for (int i = 0; i < 4; i++) {

            if (newCard.equals(cards[i])) {

                System.out.println(
                        "Duplicate found: " + newCard);

                duplicateFound = true;
                break;
            }
        }

        if (!duplicateFound) {

            cards[4] = newCard;

            System.out.println(
                    "Card added: " + newCard);
        }
    }
}