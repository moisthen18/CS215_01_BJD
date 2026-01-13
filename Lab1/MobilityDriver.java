package Lab1;

import java.util.Scanner;

public class MobilityDriver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        IsMobile walker = new Pedestrian();
        IsMobile biker = new Cyclist();

        System.out.print("Enter flat distance (km): ");
        double flatDistance = sc.nextDouble();

        System.out.print("Enter elevated distance (km): ");
        double slopeDistance = sc.nextDouble();

        System.out.print("Enter slope angle (degrees): ");
        double angle = sc.nextDouble();

        System.out.println("\n--- Pedestrian ---");
        System.out.println("Flat time: " + walker.travelFlat(flatDistance) + " hours");
        System.out.println("Elevated time: " + walker.travelElevated(slopeDistance, angle) + " hours");

        System.out.println("\n--- Cyclist ---");
        System.out.println("Flat time: " + biker.travelFlat(flatDistance) + " hours");
        System.out.println("Elevated time: " + biker.travelElevated(slopeDistance, angle) + " hours");

        sc.close();
    }
}
