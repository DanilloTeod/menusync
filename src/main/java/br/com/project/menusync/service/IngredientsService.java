package br.com.project.menusync.service;

import br.com.project.menusync.entity.Ingredient;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class IngredientsService {
    private final List<Ingredient> ingredients = new ArrayList<>();
    private int nextId = 1;

    public Ingredient createIngredient(String name, boolean available) {
        for (Ingredient ingredient : ingredients) {
            if (ingredient.getName().equalsIgnoreCase(name)){
                return null;
            }
        }

        Ingredient newIngredient = new Ingredient(nextId, name, available);
        ingredients.add(newIngredient);
        nextId++;
        return newIngredient;
    }

    public List<Ingredient> getIngredients() {
        return List.copyOf(ingredients);
    }

    public Ingredient getIngredientById(int id) {
        for(Ingredient ingredient : ingredients){
            if(ingredient.getId() == id){
                return ingredient;
            }
        }
        return null;
    }

    public Ingredient getIngredientByName(String name) {
        for(Ingredient ingredient : ingredients){
            if(ingredient.getName().equalsIgnoreCase(name)){
                return ingredient;
            }
        }
        return null;
    }

    public Ingredient updateAvailability(int id, boolean available) {
        Ingredient ingredient = getIngredientById(id);

        if(ingredient == null) {
            return null;
        }

        ingredient.setAvailable(available);

        return ingredient;
    }

    public boolean deleteIngredientById(int id) {
        Ingredient ingredient = getIngredientById(id);

        if(ingredient == null) {
            return false;
        }

        ingredients.remove(ingredient);
        return true;
    }

}
