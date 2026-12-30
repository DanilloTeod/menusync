package br.com.project.menusync.service;

import br.com.project.menusync.entity.Ingredient;
import br.com.project.menusync.exception.ConflictException;
import br.com.project.menusync.exception.NotFoundException;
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
                throw new ConflictException("Ingredient already exists.");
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
        throw new NotFoundException("Ingredient not found.");
    }

    public Ingredient getIngredientByName(String name) {
        for(Ingredient ingredient : ingredients){
            if(ingredient.getName().equalsIgnoreCase(name)){
                return ingredient;
            }
        }
        throw new NotFoundException("Ingredient not found.");
    }

    public Ingredient updateAvailability(int id, boolean available) {
        Ingredient ingredient = getIngredientById(id);

        ingredient.setAvailable(available);
        return ingredient;
    }

    public void deleteIngredientById(int id) {
        Ingredient ingredient = getIngredientById(id);

        ingredients.remove(ingredient);
    }

}
