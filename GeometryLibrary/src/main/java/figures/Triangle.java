package figures;

public class Triangle {

    double A;
    double B;
    double C;

    public Triangle(double A, double B, double C) {
        this.A = A;
        this.B = B;
        this.C = C;
    }
    public double Area() {

        double p = Perimeter() / 2;
        return Math.round(Math.sqrt(p * (p - A) * (p - B) * (p - C)));

    }
    public double Perimeter() {
        return A + B + C;
    }
    public double getA() {
        return A;
    }
    public double getB() {
        return B;
    }
    public double getC() {
        return C;
    }


}
