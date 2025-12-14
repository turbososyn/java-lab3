import controller.ShapeController;
import model.*;
import view.ShapeView;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[]{
                new Rectangle("Red", 4, 5),
                new Circle("Blue", 3),
                new Triangle("Green", 6, 4),
                new Rectangle("Yellow", 2, 8),
                new Circle("Red", 2.5),
                new Triangle("Blue", 10, 3),
                new Rectangle("Green", 7, 3),
                new Circle("Yellow", 4),
                new Triangle("Red", 5, 5),
                new Rectangle("Blue", 1.5, 9)
        };

        ShapeController controller = new ShapeController(shapes);
        ShapeView view = new ShapeView();

        view.printTitle("ALL SHAPES");
        view.printShapes(controller.getShapes());

        view.printTitle("DRAW ALL");
        for (Shape s : controller.getShapes()) {
            s.draw();
        }

        view.printTitle("TOTAL AREA");
        view.printMessage(String.format("%.2f", controller.totalArea()));

        view.printTitle("TOTAL AREA OF CIRCLES");
        view.printMessage(String.format("%.2f",
                controller.totalAreaByClass(Circle.class)));

        view.printTitle("SORTED BY AREA");
        view.printShapes(controller.sortedCopy(new ShapeAreaComparator()));

        view.printTitle("SORTED BY COLOR");
        view.printShapes(controller.sortedCopy(new ShapeColorComparator()));
    }
}
