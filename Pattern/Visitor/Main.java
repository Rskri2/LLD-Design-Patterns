package Pattern.Visitor;

public class Main {
    public static void main(String[] args) {
        RoomMaintainenceVisitor visitor = new RoomMaintainenceVisitor();
        iRoom room = new SingleRoom();
        room.accept(visitor);
    }
}
