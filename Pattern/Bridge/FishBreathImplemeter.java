package Pattern.Bridge;

public class FishBreathImplemeter extends BreathImplementer{

    @Override
    void breathe() {
        System.out.println("Using gills");
    }
}
