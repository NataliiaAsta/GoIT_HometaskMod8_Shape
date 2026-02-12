public class Main {
    public static void main (String[] args){

        ShapeTester printer = new ShapeTester();

        Shape[] shapes = {
                new Circle(),
                new Square(),
                new Rectangle(),
                new Oval(),
                new Trapezoid()
        };

        for (Shape shape:shapes) {
            printer.printShapeName(shape);
        }
    }
}