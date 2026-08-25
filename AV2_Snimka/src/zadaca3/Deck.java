package zadaca3;

import java.util.*;

public class Deck {
    private PlayingCard[] cards;
    private boolean[] isDealt;
    private int dealtTotal;
    public Deck(){
        cards = new PlayingCard[52];
        for (int i = 0; i < PlayingCardType.values().length; i++){
            for (int j = 0; j < 13; j++){
                cards[i * 13 + j] = new PlayingCard(j+2, PlayingCardType.values()[i]);
            }
        }
        dealtTotal = 0;
        isDealt = new boolean[52];
    }

    public PlayingCard[] getCards() {
        return cards;
    }

    public void setCards(PlayingCard[] cards) {
        this.cards = cards;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Deck deck = (Deck) o;
        return Objects.deepEquals(cards, deck.cards);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(cards);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (PlayingCard card : cards){
            stringBuilder.append(card.toString());
            stringBuilder.append("\n");
        }

        return stringBuilder.toString();
    }

    public boolean hasCardsLeft() {
        return (cards.length - dealtTotal) > 0;
    }

    public PlayingCard[] shuffle() {
        //Collections
        List<PlayingCard> playingCardList = Arrays.asList(cards);
        Collections.shuffle(playingCardList);
        return cards;
    }

    public PlayingCard dealCard() {
        if (!hasCardsLeft()) return null;

        int card = (int) (Math.random() * 52);

//        Random random = new Random();
//        random.nextInt(52);

        if (!isDealt[card]) {
            isDealt[card] = true;
            dealtTotal++;
            return cards[card];
        }

        return dealCard(); //if you picked a card that's already dealt, try again
    }

    public static void main (String[] args) {
        Deck deck = new Deck();
//        System.out.println(deck);
//
//        deck.shuffle();
//        System.out.println(deck);

        PlayingCard card;
        while (deck.hasCardsLeft()){
            System.out.println(deck.dealCard());
        }
    }
}
