package Pattern.Game;

public class PieceO extends PlayingPiece {
    PlayingPiece piece;
    String shape;
    public PieceO (TotalPiece piece){
        super(piece, "O");
        shape = "O";
    }
}
