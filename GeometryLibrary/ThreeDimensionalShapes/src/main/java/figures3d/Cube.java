package figures3d;

public class Cube {
    double side;


    public Cube(double side)
    {
        this.side = side;
    }
    public double getSide()
    {
        return side;
    }
    public double Area()
    {
        return 6 * Math.pow(side, 2);
    }
    public double Volume()
    {
        return Math.pow(side, 3);
    }
}
