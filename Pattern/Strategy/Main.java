package Pattern.Strategy;

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new OffroadVehicle(new NormalDrive());
        vehicle.drive();
    }
}
