package lektion2;

public class PlayingCard {
    private String color;
    private int value;
    private boolean beenDrawn;
    private String suit;
    private boolean isFaceCard;
    private boolean isAceCard;
    private String rank;

    public PlayingCard(String color, int value, boolean beenDrawn, String suit, boolean isFaceCard, boolean isAceCard, String rank) {
        this.color = color;
        this.value = value;
        this.beenDrawn = beenDrawn;
        this.suit = suit;
        this.isFaceCard = isFaceCard;
        this.isAceCard = isAceCard;
        this.rank = rank;
    }

}
