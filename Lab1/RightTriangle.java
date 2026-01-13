package Lab1;

import java.util.ArrayList;

public class RightTriangle extends Polygon
{
    // Constructor
    public RightTriangle(ArrayList<Double> sides) throws Exception
    {
        super(sides);

        // A triangle must have exactly 3 sides
        if (sides.size() != 3) {
            throw new Exception("Right triangle must have exactly 3 sides.");
        }

        // Optional validation: check Pythagorean theorem
        double a = sides.get(0);
        double b = sides.get(1);
        double c = sides.get(2);

        if (Math.abs(a * a + b * b - c * c) > 0.0001) {
            throw new Exception("Sides do not form a right triangle.");
        }
    }

    // Area = (1/2) * base * height
    @Override
    public double computeArea()
    {
        return 0.5 * sides.get(0) * sides.get(1);
    }
}
