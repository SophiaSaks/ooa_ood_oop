package lektion3.DecoratorShape;

public class BlueShapeDecorator extends ShapeDecorator{
    public BlueShapeDecorator(Shape decoraatedShape){
        super(decoraatedShape);
    }

    @Override
    public void draw(){
        decoratedShape.draw();
        setBlueFill(decoratedShape);
    }

    private void setBlueFill(Shape decoratedShape){
        System.out.println("Fill: blue " );
    }
}
