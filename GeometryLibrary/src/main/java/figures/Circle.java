package figures;

public class Circle {
    double radius;
    public Circle(double radius){
        this.radius=radius;
    }

    public double Area() {
        return Math.round(Math.PI * radius * radius);
    }
    public double Diameter() {
        return 2 * radius;
    }

    public  double Perimeter() {
        return Math.round(2 * Math.PI * radius);
    }

    public double getRadius() {
        return radius;
    }

}
