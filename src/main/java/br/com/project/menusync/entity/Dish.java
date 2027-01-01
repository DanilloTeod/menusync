package br.com.project.menusync.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Entity
@Table(name = "dish")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Dish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @ManyToMany
    @JoinTable(name = "dish_ingredient",
            joinColumns = @JoinColumn(name = "dish_id"),
            inverseJoinColumns = @JoinColumn(name = "ingredient_id"))
    private Set<Ingredient> ingredients = new HashSet<>();// conjunto que só aceita obj Ingredient
    // Set: adicionar, remover, percorrer
    // set x list: set nao aceita repetidos list aceita, set nao aceita get(0)

    public Dish(String name) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be null or blank.");
        }

        this.name = name;
    }


}
