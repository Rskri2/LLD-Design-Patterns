package Pattern.Visitor;

public class DoubleRoom implements iRoom{
    public int price = 200;
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
