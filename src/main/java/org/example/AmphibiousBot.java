package org.example;
import java.util.UUID;

public class AmphibiousBot implements Drivable, Flyable, Swimmable {
    public String id;

    // Création d'un identifiant unique
    public AmphibiousBot() {
        this.id = UUID.randomUUID().toString();
    }
    public void drive(){
        System.out.println("AmphibiousBot : " + id + "se déplace sur roues");
    }
    public void fly() {System.out.println("AmphibiousBot : " + id + "bat des ailes mécaniques");};
    public void swim() {System.out.println("AmphibiousBot : " + id + "nage sur le lac");}

}

