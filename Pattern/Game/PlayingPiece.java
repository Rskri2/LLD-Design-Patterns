package Pattern.Game;

public class PlayingPiece {
    TotalPiece piece;
    String shape;
    public PlayingPiece(TotalPiece piece){
        this.piece = piece;
    }
    public PlayingPiece(TotalPiece piece, String shape){
        this.piece = piece;
        this.shape = shape;
    }
}
