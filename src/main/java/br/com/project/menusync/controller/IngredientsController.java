package br.com.project.menusync.controller;

import br.com.project.menusync.dto.CreateIngredientDTO;
import br.com.project.menusync.dto.UpdateIngredientDTO;
import br.com.project.menusync.entity.Ingredient;
import br.com.project.menusync.service.IngredientsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredients")
public class IngredientsController {

    private final IngredientsService ingredientsService;

    public IngredientsController(IngredientsService ingredientsService) {
        this.ingredientsService = ingredientsService;
    }

    @GetMapping
    public ResponseEntity<List<Ingredient>> getIngredients(){
        List<Ingredient> ingredients = ingredientsService.getIngredients();
        return new ResponseEntity<>(ingredients, HttpStatus.OK);
    }

    @GetMapping(params = "name")
    public ResponseEntity<Ingredient> getIngredientByName(@RequestParam("name") String name) {
        Ingredient ingredient = ingredientsService.getIngredientByName(name);

        if(ingredient == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return new ResponseEntity<>(ingredient, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ingredient> getIngredientById(@PathVariable("id") int id){
        Ingredient ingredient = ingredientsService.getIngredientById(id);

        if(ingredient == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return new ResponseEntity<>(ingredient, HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<Ingredient> createIngredient(@RequestBody CreateIngredientDTO data) {

        Ingredient addedIngredient = ingredientsService.createIngredient(data.getName(), data.isAvailable());

        if(addedIngredient == null){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return new ResponseEntity<>(addedIngredient, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Ingredient> updateIngredientAvailability(@PathVariable("id") int id,
    @RequestBody UpdateIngredientDTO data) {

        Ingredient ingredient = ingredientsService.updateAvailability(id, data.isAvailable());

        if(ingredient == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return new ResponseEntity<>(ingredient, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIngredient(@PathVariable("id") int id) {
        boolean deleted = ingredientsService.deleteIngredientById(id);

        if(!deleted){ // inst true
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // removed
    }

}
