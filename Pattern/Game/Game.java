package Pattern.Game;

import java.util.*;

public class Game {
    Deque<Player> players;
    Board board;
    public Game(){
        PlayingPiece cross = new PieceX(TotalPiece.CROSS);
        PlayingPiece circle = new PieceO(TotalPiece.CIRCLE);
        Player p1 = new Player(cross, "Player1");
        Player p2 = new Player(circle, "Player2");
        this.players = new ArrayDeque<>();
        this.players.add(p1);
        this.players.add(p2);
        this.board = new Board(3);
    }
    public String playGame(){
        boolean tie = false;
        while(!tie){
            if(!board.checkEmptySpace()){
                tie = true;
                break;
            }
            board.printBoard();
            Player curr = players.getFirst();
            players.removeFirst();
            System.out.println(curr.name+"Enter your choice");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            int row = Integer.parseInt(input.split(",")[0]);
            int col = Integer.parseInt(input.split(",")[1]);
            if(!board.addPiece(curr.piece, row, col)){
                System.out.println("Error");
                players.addFirst(curr);
                continue;
            }
            players.addLast(curr);
            if(board.checkWinner(curr.piece, row, col)){
                return curr.name;
            }
        }
        return "tie";
    }
}
