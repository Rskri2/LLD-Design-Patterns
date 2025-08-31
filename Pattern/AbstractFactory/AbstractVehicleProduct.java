package Pattern.AbstractFactory;

public class AbstractVehicleProduct{
    public AbstractFactory getFactory(String type){
        if(type.equals("Economic"))return new EconomicCarFactory();
        else if(type.equals("Luxury"))return new LuxuryCarFactory();
        return null;
    }
}
