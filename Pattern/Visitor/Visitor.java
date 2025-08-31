package Pattern.Visitor;

public interface Visitor {
    void visit(SingleRoom singleRoom);
    void visit(DoubleRoom doubleRoom);
}
