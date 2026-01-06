package org.example;
import java.util.UUID;

public class SubMarine implements Swimmable {
    public String id;

    // Création d'un identifiant unique
    public SubMarine() {
        this.id = UUID.randomUUID().toString();
    }
    public void swim(){
        System.out.println("SubMarine : " + id + "plonge et nage");
    }

}

