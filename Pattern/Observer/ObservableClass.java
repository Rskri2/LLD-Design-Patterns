package Pattern.Observer;

import java.util.ArrayList;
import java.util.List;

public class ObservableClass implements Observable{
    List<Observer> observers;
    int stockCount;
    public ObservableClass(){
        observers = new ArrayList<>();
    }
    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void setstockCount(int stockCount) {
        if(this.stockCount == 0)notifyP(stockCount);
        this.stockCount = stockCount;
    }

    @Override
    public void notifyP(int stockCount) {
        for(Observer ob:observers){
            ob.update(stockCount);
        }
    }
}
