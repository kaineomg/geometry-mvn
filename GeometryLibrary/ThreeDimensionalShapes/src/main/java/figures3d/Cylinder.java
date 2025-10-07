package figures3d;

public class Cylinder {
    private double radius;
    private double height;
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public double Volume() {

        return Math.PI * Math.pow(radius, 2) * height;
    }

    public double Area() {

        return 2 * Math.PI * radius * (radius + height);
    }

    public double getRadius() {

        return radius;
    }

    public double getHeight() {

        return height;
    }
}
