package org.example;
import java.util.UUID;

public class DuckBot implements Drivable, Flyable, Swimmable {
    public String id;

    // Création d'un identifiant unique
    public DuckBot() {
        this.id = UUID.randomUUID().toString();
    }
    public void drive(){
        System.out.println("DuckBot : " + id+ "se déplace sur roues");
    }
    public void fly() {System.out.println("DuckBot : " + id +"bat des ailes mécaniques");};
    public void swim() {System.out.println("DuckBot : " + id +"nage sur le lac");}

}

