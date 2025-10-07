package logic;

import figures3d.Cube;
import figures3d.Cylinder;
import figures3d.Sphere;

public class ThreeDimensionalShapes {
    public void compareByArea3d(Sphere sphere, Cylinder cylinder, Cube cube) {
        double sphereArea = sphere.Area();
        double cylinderArea = cylinder.Area();
        double cubeArea = cube.Area();

        if (sphereArea > cylinderArea && sphereArea > cubeArea) {
            System.out.println(sphereArea + " - у сферы самая большая площадь");
        } else if (cylinderArea > sphereArea && cylinderArea > cubeArea) {
            System.out.println(cylinderArea + " - у цилиндра самая большая площадь");
        } else if (cubeArea > sphereArea && cubeArea > cylinderArea) {
            System.out.println(cubeArea + " - у куба самая большая площадь");
        } else {
            System.out.println("Есть одинаковые площади");
        }
    }

}
