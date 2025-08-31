package Pattern.Game;

public class Board {
    PlayingPiece[][] board;
    int n;
    public Board(int n){
        board = new PlayingPiece[n][n];
        this.n = n;
    }
    public boolean checkEmptySpace(){
        boolean emptySpace = false;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == null){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean addPiece(PlayingPiece piece, int row, int col){
        if(board[row][col] != null)return false;
        board[row][col] = piece;
        return true;
    }
    public boolean checkWinner(PlayingPiece piece, int row, int col){
        boolean rowSame = true, colSame = true, leftDiagSame = true, rightDiagSame = true;
        for(int i = 0; i < n; i++){
            if(board[row][i] != piece)rowSame = false;

            if(board[i][col] != piece)colSame = false;

            if(board[i][i] != piece) leftDiagSame = false;

            if(board[i][n-1-i] != piece)rightDiagSame = false;
        }
        return rowSame || colSame || leftDiagSame || rightDiagSame;
    }
    public void printBoard(){
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] != null) System.out.print(board[i][j].shape);
                else System.out.print(" ");
                System.out.print("|  ");
            }
            System.out.println();
        }
    }
}
