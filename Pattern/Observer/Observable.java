package Pattern.Observer;

public interface Observable {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void setstockCount(int stockCount);
    void notifyP(int stockCount);
}
