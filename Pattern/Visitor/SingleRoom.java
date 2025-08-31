package Pattern.Visitor;

public class SingleRoom implements iRoom{
    public int price = 100;
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
