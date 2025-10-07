package org.example;
import GeometryUtils.GeometryUtils;
import figures.*;
import figures3d.Cube;
import figures3d.Cylinder;
import figures3d.Sphere;
import logic.ThreeDimensionalShapes;

public class Main {
    public static void main(String[] args) {
        ThreeDimensionalShapes tds= new ThreeDimensionalShapes();
        Cube cube = new Cube(4);
        Cylinder cylinder = new Cylinder(2,4);
        Sphere sphere = new Sphere(5);
        GeometryUtils gu =new GeometryUtils();
        Circle сircle = new Circle(3);
        Triangle tri = new Triangle(14,12,12);
        Rectangle rec = new Rectangle(4,5);
        System.out.println(tri.Area());
        System.out.println(tri.Perimeter());
        System.out.println(сircle.Area());
        System.out.println(сircle.Perimeter());
        System.out.println(rec.Area());
        System.out.println(rec.Perimeter());
        System.out.println(сircle.Diameter());
        gu.compareByArea(сircle,tri,rec);
        tds.compareByArea3d(sphere,cylinder,cube);
    }
}