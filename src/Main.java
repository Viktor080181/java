public class Main {
    public static void main(String[] args) {

        Shape[] shapes = {
                new Circle(5.0),      // Круг с радиусом 5
                new Rectangle(4.0, 3.0), // Прямоугольник 4x3
                new Circle(3.0),      // Ещё один круг
                new Rectangle(2.0, 6.0)  // Ещё один прямоугольник
        };


        for (Shape shape : shapes) {

            System.out.print("Площадь через shape.area(): ");
            double area = shape.area();
            System.out.println(area);


            ShapeUtils.printArea(shape);

            System.out.println(); // Пустая строка для разделения
        }
    }
}