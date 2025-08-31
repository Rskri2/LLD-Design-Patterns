package Pattern.Interpreter;

public class Main {
    public static void main(String[] args) {
        Context context = new Context();
        context.put("A", 2);
        context.put("B", 10);
        AbstractExpression expression =
                new NonTerminalExpression(new TerminalExpression("A"), new TerminalExpression("B"));
        System.out.println(expression.interpret(context));

    }
}
