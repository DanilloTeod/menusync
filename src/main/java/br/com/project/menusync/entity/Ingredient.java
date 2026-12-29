package br.com.project.menusync.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Ingredient {
    private int id;
    private final String name;

    @Setter
    private boolean available; // must not be final, because the available cant be const

    public Ingredient(int id, String name, boolean available) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be null or blank.");
        }

        this.id = id;
        this.name = name;
        this.available = available;
    }

    public Ingredient(String name, boolean available) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be null or blank.");
        }

        this.name = name;
        this.available = available;
    }

}
