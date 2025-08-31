package Pattern.Visitor;

public class RoomMaintainenceVisitor implements Visitor{
    @Override
    public void visit(SingleRoom singleRoom) {
        System.out.println("Maintenance in single room");
    }

    @Override
    public void visit(DoubleRoom doubleRoom) {
        System.out.println("Maintenance in double room");
    }
}
