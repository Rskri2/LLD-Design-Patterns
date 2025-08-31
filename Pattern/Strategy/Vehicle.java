package Pattern.Strategy;

public class Vehicle {
    DrivingStrategy strategy;
    public Vehicle(DrivingStrategy strategy){
        this.strategy = strategy;
    }
    public void drive(){
        strategy.drive();
    }
}
