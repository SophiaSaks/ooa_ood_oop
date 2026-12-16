package lektion4.FactoryShapes;

public class ShapeMakerDemo {
    public static void main(String[] args) {
        ShapeFactory shapeMaker = new ShapeFactory();

        Shape circle = shapeMaker.createShape("circle");
        circle.draw();
        Shape rectangle = shapeMaker.createShape("rectangle");
        rectangle.draw();
        Shape square = shapeMaker.createShape("square");
        square.draw();

    }
}
