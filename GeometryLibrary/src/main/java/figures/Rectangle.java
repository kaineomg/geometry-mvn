package figures;

public class Rectangle {
    double width;
    double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double Area() {
        return Math.round(width * height);
    }
    public double Perimeter() {
        return Math.round(2 * (width + height));
    }
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

}
