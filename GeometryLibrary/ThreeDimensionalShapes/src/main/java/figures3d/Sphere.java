package figures3d;

public class Sphere {
    double radius;

    public Sphere(double radius) {

        this.radius = radius;
    }
    public double Area() {

        return 4 * Math.PI * Math.pow(radius, 2);
    }
    public double Volume() {

        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }
    public double getRadius() {

        return radius;
    }
}
