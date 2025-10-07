package org.example;

import figures.Circle;
import figures.Rectangle;
import figures.Triangle;

public class GeometryUtils {

    public void compareByArea(Circle circle, Triangle triangle, Rectangle rectangle) {
        double circleArea = circle.Area();
        double triangleArea = triangle.Area();
        double rectangleArea = rectangle.Area();

        if (circleArea > triangleArea && circleArea > rectangleArea) {
            System.out.println(circleArea + " - у круга самая большая площадь");
        } else if (triangleArea > circleArea && triangleArea > rectangleArea) {
            System.out.println(triangleArea + " - у треугольника самая большая площадь");
        } else if (rectangleArea > circleArea && rectangleArea > triangleArea) {
            System.out.println(rectangleArea + " - у прямоугольника самая большая площадь");
        } else {
            System.out.println("Есть одинаковые площади");
        }
    }

}