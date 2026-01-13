package Lab1;

import java.util.ArrayList;

public class Rectangle extends Polygon
{
    // 
    public Rectangle(ArrayList<Double> sides) throws Exception
    {
        super(sides);

        if (sides.size() != 4) {
            throw new Exception("Rectangle must have 4 sides.");
        }

        if (!sides.get(0).equals(sides.get(2)) || !sides.get(1).equals(sides.get(3))) {
            throw new Exception("Invalid rec side lengths.");
        }
    }

    @Override
    public double computeArea()
    {
        return sides.get(0) * sides.get(1);
    }
}

