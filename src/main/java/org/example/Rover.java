package org.example;
import java.util.UUID;

public class Rover implements Drivable {
    public String id;

    // Création d'un identifiant unique
    public Rover() {
        this.id = UUID.randomUUID().toString();
    }
    public void drive(){
        System.out.println("Rover : " + id +"se deplace sur terrain");
    }

}

