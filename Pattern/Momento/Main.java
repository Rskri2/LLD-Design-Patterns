package Pattern.Momento;

public class Main {
    public static void main(String[] args) {
        ConfigurationOriginator originator = new ConfigurationOriginator(10, 12);
        ConfigurationCareTaker careTaker = new ConfigurationCareTaker();
        System.out.println(originator.height);
        System.out.println(originator.width);
        ConfigurationMomento snapshot = originator.createConfigurationMomento();
        careTaker.addMomento(snapshot);
        originator.setHeight(10);
        originator.setWidth(20);
        ConfigurationMomento snapshot2 = originator.createConfigurationMomento();
        careTaker.addMomento(snapshot2);
        System.out.println(originator.height);
        System.out.println(originator.width);
        ConfigurationMomento momento = careTaker.undo();
        originator.restoreMomento(momento);

        System.out.println(originator.height);
        System.out.println(originator.width);
        momento = careTaker.undo();
        originator.restoreMomento(momento);
        System.out.println(originator.width);
        System.out.println(originator.height);
    }
}
