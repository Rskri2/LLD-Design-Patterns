package Pattern.Calculator;

public class Main {
    public static void main(String[] args) {
        ArithmeticExpression expression = new Expression(new Number(1),new Number(2),Operation.MULTIPLY);
        System.out.println(expression.evaluate());
    }
}
