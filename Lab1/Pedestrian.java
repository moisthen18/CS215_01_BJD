package Lab1;

public class Pedestrian implements IsMobile {
    private final double flatSpeed = 5.0; 

    @Override
    public double travelFlat(double distkm) {
        return distkm / flatSpeed;
    }

    @Override
    public double travelElevated(double distkm, double angleDegrees) {
        double flatTime = travelFlat(distkm); // base time on flat surface
        return flatTime * (1 + angleDegrees / 15.0);
    }
}
