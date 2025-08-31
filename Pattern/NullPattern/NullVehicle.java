package Pattern.NullPattern;

public class NullVehicle implements Vehicle{

    @Override
    public int seatingCapacity() {
        return 0;
    }

    @Override
    public int fuel() {
        return 0;
    }
}
