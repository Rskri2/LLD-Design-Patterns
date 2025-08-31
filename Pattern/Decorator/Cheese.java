package Pattern.Decorator;

public class Cheese extends Toppings{
    BasePizza basePizza;
    public Cheese(BasePizza pizza){
        this.basePizza = pizza;
    }
    public int cost(){
        return basePizza.cost()+5;
    }
}
