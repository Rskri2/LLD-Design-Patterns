package Pattern.Bridge;

public abstract class Living {
    BreathImplementer breathImplementer;
    public Living(BreathImplementer breathImplementer){
        this.breathImplementer = breathImplementer;
    }
    abstract void breath();
}
