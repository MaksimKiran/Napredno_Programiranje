package zadaca3;

import java.util.Arrays;

public class MultipleDecks {
    private Deck[] decks;

    public MultipleDecks(int numDecks) {
        decks = new Deck[numDecks];
        for (int i=0; i<numDecks; i++){
            decks[i] = new Deck();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Deck deck : decks){
            sb.append(deck.toString());
            sb.append("\n");
        }

        return sb.toString();
    }

    public void shuffleByDeck(int index) {
        decks[index].shuffle();
    }

    public static void main (String[] args){
        MultipleDecks multipleDecks = new MultipleDecks(3);
        multipleDecks.shuffleByDeck(1);
        System.out.println(multipleDecks);
    }
}
