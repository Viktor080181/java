class ShapeUtils {

    public static void printArea(Circle c) {
        System.out.println("Площадь круга: " + c.area());
    }


    public static void printArea(Rectangle r) {
        System.out.println("Площадь прямоугольника: " + r.area());
    }


    public static void printArea(Shape s) {
        System.out.println("Площадь фигуры: " + s.area());
    }
}