package br.com.project.menusync.service;

import br.com.project.menusync.database.repository.IngredientRepository;
import br.com.project.menusync.entity.Ingredient;
import br.com.project.menusync.exception.ConflictException;
import br.com.project.menusync.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IngredientsService {
    private final IngredientRepository ingredientRepository;

    public IngredientsService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    public Ingredient createIngredient(String name, boolean available) {
        if (ingredientRepository.existsByNameIgnoreCase(name)){
            throw new ConflictException("Ingredient already exists.");
        }

        Ingredient newIngredient = new Ingredient(name, available);

        return ingredientRepository.save(newIngredient);
    }

    public List<Ingredient> getIngredients() {
        return ingredientRepository.findAll();
    }

    public Ingredient getIngredientById(Long id) {
        Optional<Ingredient> result = ingredientRepository.findById(id);
        if(result.isEmpty()){
            throw new NotFoundException("Ingredient not found.");
        }

        return result.get();
    }

    public Ingredient getIngredientByName(String name) {
        Optional<Ingredient> result = ingredientRepository.findByNameIgnoreCase(name);
        if(result.isEmpty()){
            throw new NotFoundException("Ingredient not found.");
        }

        return result.get();
    }

    public Ingredient updateAvailability(Long id, boolean available) {
        Ingredient ingredient = getIngredientById(id);

        ingredient.setAvailable(available);
        ingredientRepository.save(ingredient);
        return ingredient;
    }

    public void deleteIngredientById(Long id) {
        Ingredient ingredient = getIngredientById(id);

        ingredientRepository.delete(ingredient);
    }

}
