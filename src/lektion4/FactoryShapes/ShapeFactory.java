package lektion4.FactoryShapes;

public class ShapeFactory {
    public Shape createShape(String type){
        if(type.equalsIgnoreCase("square")){
            return new Square();
        }
        if(type.equalsIgnoreCase("circle")){
            return new Circle();
        }
        if(type.equalsIgnoreCase("rectangle")){
            return new Rectangle();
        }
        return null;
    }
}


