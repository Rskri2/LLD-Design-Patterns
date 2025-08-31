package Pattern.NullPattern;

public class Bike implements Vehicle{

    @Override
    public int seatingCapacity() {
        return 10;
    }

    public int fuel(){
        return 5;
    }
}
