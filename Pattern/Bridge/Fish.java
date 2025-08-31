package Pattern.Bridge;

public class Fish extends Living{

    public Fish(BreathImplementer breathImplementer) {
        super(breathImplementer);
    }

    @Override
    void breath() {
        breathImplementer.breathe();
    }
}
