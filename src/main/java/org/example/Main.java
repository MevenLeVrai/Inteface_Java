package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DuckBot duckyyy = new DuckBot();
        Rover batmobile = new Rover();
        Drone fpv = new Drone();
        SubMarine plouf = new SubMarine();

        List<Flyable> fliers   = new ArrayList<>();
        List<Swimmable> swimmers = new ArrayList<>();
        List<Drivable> drivers = new ArrayList<>();

        fliers.add(duckyyy);
        fliers.add(fpv);

        swimmers.add(plouf);
        swimmers.add(duckyyy);

        drivers.add(duckyyy);
        drivers.add(batmobile);

        System.out.println("=== Séquence de vol ===");
        MissionControl.startFlight(fliers);
        System.out.println("=== Séquence de nage ===");
        MissionControl.startDrive(drivers);
        System.out.println("=== Séquence de roulage ===");
        MissionControl.startSwim(swimmers);
    }

}