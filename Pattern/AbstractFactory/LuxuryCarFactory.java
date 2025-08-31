package Pattern.AbstractFactory;

public class LuxuryCarFactory implements AbstractFactory {
    @Override
    public Car getInstance(int price) {
        return new LuxuryCar();
    }
}
