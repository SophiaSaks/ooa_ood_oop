package lektion3.DecoratorShape;

public class RedShapeDecorator extends ShapeDecorator{
    public RedShapeDecorator(Shape decoraatedShape){
        super(decoraatedShape);
    }

    @Override
    public void draw(){
        decoratedShape.draw();
        setRedBorder(decoratedShape);
    }

    private void setRedBorder(Shape decoratedShape){
        System.out.println("Border color: Red");
    }
}
