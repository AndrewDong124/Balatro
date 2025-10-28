import java.util.ArrayList;

class Hand {
    ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    public int getValue() {
        int value = 0;
        int aces = 0;
        for (Card c : cards) {
            value += c.getValue();
            if (c.getRank().equals("Ace")) {
                aces++;
            }
        }

        while (value > 21 && aces > 0) {
            value -= 10;
            aces--;
        }
        return value;
    }

    public String toString() {
        return cards.toString();
    }
}