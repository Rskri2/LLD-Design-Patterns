package Pattern.Game;

public class PieceX extends PlayingPiece {
    PlayingPiece piece;
    String shape;
    public PieceX (TotalPiece piece){
        super(piece, "X");
        super.shape = "X";
    }
}
