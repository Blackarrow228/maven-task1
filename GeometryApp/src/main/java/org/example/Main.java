package org.example;
import com.geometry.shapes.Triangle;
import com.geometry.shapes.Circle;
import com.geometry.shapes.Rectangle;
import com.geometry.threed.Cube;
import com.geometry.threed.Sphere;
import com.geometry.utils.UnitConverter;


public class Main {
    public static void main(String[] args) {
        System.out.println("1. 2D фигуры:");

        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        Triangle triangle = new Triangle(3.0, 4.0, 5.0);

        System.out.println("круг:");
        System.out.println("радиус: " + circle.getRadius());
        System.out.println("площадь: " + circle.getArea());
        System.out.println("периметр: " + circle.getPerimeter());

        System.out.println("\nпрямоугольник:");
        System.out.println("высота: " + rectangle.getWidth() +
                ", ширина: " + rectangle.getHeight());
        System.out.println("площадь: " + rectangle.getArea());
        System.out.println("периметр: " + rectangle.getPerimeter());

        System.out.println("\nтреугольник:");
        System.out.println("площадь: " + triangle.getArea());
        System.out.println("периметр: " + triangle.getPerimeter());

        System.out.println("\n\n2. использование GeometryUtils:");

        System.out.println("площадь круга в квадратных метрах: " +
                UnitConverter.getAreaInSquareMeters(circle));
        System.out.println("площадь прямоугольника в квадратных метрах: " +
                UnitConverter.getAreaInSquareMeters(rectangle));

        System.out.println("сравнение площадей круга и прямоугольника: " +
                UnitConverter.compareAreas(circle, rectangle));

        System.out.println("\n\n3. 3D фигуры:");

        Sphere sphere = new Sphere(3.0);
        Cube cube = new Cube(2.0);

        System.out.println("сфера:");
        System.out.println("радиус: " + sphere.getRadius());
        System.out.println("объем: " + sphere.getVolume());
        System.out.println("площадь: " + sphere.getSurfaceArea());

        System.out.println("\nкуб:");
        System.out.println("сторона: " + cube.getSide());
        System.out.println("объем: " + cube.getVolume());
        System.out.println("площадь: " + cube.getSurfaceArea());
    }
}