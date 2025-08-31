package Pattern.Factory;
public class ShapeFactory {
    public Shape createShape(String type){
        if(type.equals("Circle"))return new Circle();
        else if(type.equals("Rectangle"))return new Rectangle();
        return null;
    }

}
