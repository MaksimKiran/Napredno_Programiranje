package zadaca3;

import java.util.Objects;

public class PlayingCard {
    private int rank;
    private PlayingCardType playingCardType;

    public PlayingCard(int rank, PlayingCardType playingCardType) {
        this.rank = rank;
        this.playingCardType = playingCardType;
    }

    @Override
    public String toString() {
        return String.format("%d %s", rank, playingCardType.name());
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public PlayingCardType getPlayingCardType() {
        return playingCardType;
    }

    public void setPlayingCardType(PlayingCardType playingCardType) {
        this.playingCardType = playingCardType;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PlayingCard that = (PlayingCard) o;
        return rank == that.rank && playingCardType == that.playingCardType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(rank, playingCardType);
    }
}
