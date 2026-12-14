package lektion3.DecoratorShape;

public class DecoratorPatternDemo {
    public static void main(String[] args) {
        Shape circle = new Circle();
        Shape redCircle = new RedShapeDecorator(new Circle());

        Shape redRectangle = new RedShapeDecorator(new BlueShapeDecorator(new Rectangle()));

        circle.draw();
        redCircle.draw();
        redRectangle.draw();

    }
}
