package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class RecipeController {

    private final RecipeRepository recipeRepository;

    // Spring übergibt das Repository automatisch (Dependency Injection)
    public RecipeController(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    /** GET /recipes: liest alle Rezepte aus der Datenbank. */
    @GetMapping("/recipes")
    public List<Recipe> getRecipes() {
        return recipeRepository.findAll();
    }

    /** POST /recipes: speichert ein neues Rezept (als JSON geschickt) in der Datenbank. */
    @PostMapping("/recipes")
    public ResponseEntity<Recipe> createRecipe(@RequestBody Recipe recipe) {
        if (recipe.getTitle() == null || recipe.getTitle().isBlank()) {
            return ResponseEntity.badRequest().build(); // 400: ohne Titel kein Rezept
        }
        recipe.setId(null); // die ID vergibt die Datenbank
        Recipe saved = recipeRepository.save(recipe);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved); // 201 Created
    }

    /** DELETE /recipes/{id}: löscht ein Rezept aus der Datenbank. */
    @DeleteMapping("/recipes/{id}")
    public ResponseEntity<Void> deleteRecipe(@PathVariable Long id) {
        if (!recipeRepository.existsById(id)) {
            return ResponseEntity.notFound().build(); // 404: gibt es nicht
        }
        recipeRepository.deleteById(id);
        return ResponseEntity.noContent().build(); // 204: gelöscht
    }
}
