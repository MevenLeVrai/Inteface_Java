package org.example;
import java.util.UUID;

public class Drone implements Flyable {
    public String id;

    // Création d'un identifiant unique
    public Drone() {
        this.id = UUID.randomUUID().toString();
    }
    public void fly(){
        System.out.println("Drone"+id+"Décolle et vole");
    }
}

