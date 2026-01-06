package org.example;

import java.util.List;

public class MissionControl {

    public static void startFlight(List<Flyable> fliers) {
        for (Flyable f : fliers) {
            f.fly(); // pas de cast, pas de instanceof, pas de new Drone/Rover/etc.
        }
    }

    public static void startSwim(List<Swimmable> swimmers) {
        for (Swimmable s : swimmers) {
            s.swim();
        }
    }

    public static void startDrive(List<Drivable> drivers) {
        for (Drivable d : drivers) {
            d.drive();
        }
    }
}
