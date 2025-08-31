package Pattern.Observer;

public class Main {
    public static void main(String[] args) {
        Observable observable = new ObservableClass();
        Observer observer = new MobileNotification("ram@gmail.com");
        observable.addObserver(observer);
        observable.setstockCount(100);
    }
}
