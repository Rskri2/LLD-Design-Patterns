package Pattern.AbstractFactory;

public class EconomicCarFactory implements AbstractFactory{
    @Override
    public Car getInstance(int price) {
        return new EconomicCar();
    }
}
