package Lab1;

public class Cyclist implements IsMobile {
    private final double flatSpeed = 15.0; 

    @Override
    public double travelFlat(double distkm) {
        return distkm / flatSpeed;
    }

    @Override
    public double travelElevated(double distkm, double angleDegrees) {
        double flatTime = travelFlat(distkm);
        return flatTime * (1 + (angleDegrees * 1.4) / 15.0);
    }
}
