package Pattern.Decorator;

public class Main {
    public static void main(String[] args) {
        BasePizza p = new Cheese(new Cheese(new CheeseBrust()));
        System.out.println(p.cost());
    }
}
