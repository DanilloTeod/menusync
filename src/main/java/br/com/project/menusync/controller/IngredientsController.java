package br.com.project.menusync.controller;

import br.com.project.menusync.dto.CreateIngredientDTO;
import br.com.project.menusync.dto.UpdateIngredientDTO;
import br.com.project.menusync.entity.Ingredient;
import br.com.project.menusync.service.IngredientsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredients")
public class IngredientsController {

    private final IngredientsService ingredientsService;

    public IngredientsController(IngredientsService ingredientsService) {
        this.ingredientsService = ingredientsService; // dependence injection
    }

    @GetMapping
    public ResponseEntity<List<Ingredient>> getIngredients(){
        List<Ingredient> ingredients = ingredientsService.getIngredients();
        return new ResponseEntity<>(ingredients, HttpStatus.OK);
    }

    @GetMapping(params = "name")
    public ResponseEntity<Ingredient> getIngredientByName(@RequestParam("name") String name) {
        Ingredient ingredient = ingredientsService.getIngredientByName(name);

        return new ResponseEntity<>(ingredient, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ingredient> getIngredientById(@PathVariable("id") Long id){
        Ingredient ingredient = ingredientsService.getIngredientById(id);

        return new ResponseEntity<>(ingredient, HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<Ingredient> createIngredient(@Valid @RequestBody CreateIngredientDTO data) {
        Ingredient addedIngredient = ingredientsService.createIngredient(data.getName(), data.getAvailable());

        return new ResponseEntity<>(addedIngredient, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Ingredient> updateIngredientAvailability(@PathVariable("id") Long id,
    @Valid @RequestBody UpdateIngredientDTO data) {
        Ingredient ingredient = ingredientsService.updateAvailability(id, data.getAvailable()); //data.isAvailable() para boolean

        return new ResponseEntity<>(ingredient, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIngredient(@PathVariable("id") Long id) {
        ingredientsService.deleteIngredientById(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // removed
    }

}
