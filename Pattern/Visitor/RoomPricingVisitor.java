package Pattern.Visitor;

public class RoomPricingVisitor implements Visitor{

    @Override
    public void visit(SingleRoom room) {
        System.out.println(room.price);
    }

    @Override
    public void visit(DoubleRoom room) {
        System.out.println(room.price);
    }
}
