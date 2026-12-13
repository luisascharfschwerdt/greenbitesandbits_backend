package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Legt beim Start drei Beispielrezepte an, aber nur, wenn die Datenbank noch leer ist.
 * So ist die Liste im Frontend nach dem ersten Deployment nicht leer.
 */
@Component
public class StarterRecipes implements CommandLineRunner {

    private final RecipeRepository recipeRepository;

    public StarterRecipes(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @Override
    public void run(String... args) {
        if (recipeRepository.count() > 0) {
            return;
        }
        recipeRepository.saveAll(List.of(
                new Recipe("Overnight Oats", "Soak oats in milk overnight", List.of("Oats", "Milk", "Banana"), 5, "Candela", 5),
                new Recipe("Lentil Salad", "Mix lentils with vegetables and lemon", List.of("Lentils", "Tomato", "Cucumber", "Lemon"), 15, "Luisa", 4),
                new Recipe("Avocado Toast", "Wholegrain bread with avocado and egg", List.of("Bread", "Avocado", "Egg"), 10, "Candela", 5)
        ));
    }
}
