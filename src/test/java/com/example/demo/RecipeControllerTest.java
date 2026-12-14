package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Testet die REST-Endpunkte GET /recipes und POST /recipes.
 * MockMvc schickt "simulierte" HTTP-Anfragen an den Controller,
 * ohne dass ein echter Server gestartet werden muss.
 * Die Datenbank wird durch eine Attrappe (Mock) des RecipeRepository ersetzt.
 */
@WebMvcTest(RecipeController.class)
class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RecipeRepository recipeRepository;

    private List<Recipe> testRecipes() {
        Recipe oats = new Recipe("Overnight Oats", "Soak oats in milk overnight", List.of("Oats", "Milk", "Banana"), 5, "Candela", 5);
        oats.setId(1L);
        Recipe salad = new Recipe("Lentil Salad", "Mix lentils with vegetables and lemon", List.of("Lentils", "Tomato"), 15, "Luisa", 4);
        salad.setId(2L);
        return List.of(oats, salad);
    }

    @Test
    void getRecipesReturnsStatusOk() throws Exception {
        when(recipeRepository.findAll()).thenReturn(testRecipes());

        mockMvc.perform(get("/recipes"))
                .andExpect(status().isOk());
    }

    @Test
    void getRecipesReturnsAllRecipesFromTheDatabaseAsJson() throws Exception {
        when(recipeRepository.findAll()).thenReturn(testRecipes());

        mockMvc.perform(get("/recipes"))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].title").value("Overnight Oats"))
                .andExpect(jsonPath("$[0].ingredients", hasSize(3)))
                .andExpect(jsonPath("$[1].author").value("Luisa"));
    }

    @Test
    void postRecipeSavesItAndReturnsCreated() throws Exception {
        // save() gibt das Rezept so zurück, wie die Datenbank es speichert: mit ID
        when(recipeRepository.save(any(Recipe.class))).thenAnswer(call -> {
            Recipe recipe = call.getArgument(0);
            recipe.setId(42L);
            return recipe;
        });

        String json = """
                {
                  "title": "Pasta Pesto",
                  "description": "Cook pasta, add pesto",
                  "ingredients": ["Pasta", "Pesto"],
                  "prepTimeMinutes": 12,
                  "author": "Luisa",
                  "rating": 4
                }
                """;

        mockMvc.perform(post("/recipes").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(42))
                .andExpect(jsonPath("$.title").value("Pasta Pesto"))
                .andExpect(jsonPath("$.ingredients", hasSize(2)));

        verify(recipeRepository).save(any(Recipe.class));
    }

    @Test
    void postRecipeWithoutTitleIsRejected() throws Exception {
        mockMvc.perform(post("/recipes").contentType(MediaType.APPLICATION_JSON).content("{\"title\": \"\"}"))
                .andExpect(status().isBadRequest());

        verify(recipeRepository, never()).save(any(Recipe.class));
    }

    @Test
    void deleteRecipeRemovesItAndReturnsNoContent() throws Exception {
        when(recipeRepository.existsById(7L)).thenReturn(true);

        mockMvc.perform(delete("/recipes/7"))
                .andExpect(status().isNoContent());

        verify(recipeRepository).deleteById(7L);
    }

    @Test
    void deleteUnknownRecipeReturnsNotFound() throws Exception {
        when(recipeRepository.existsById(99L)).thenReturn(false);

        mockMvc.perform(delete("/recipes/99"))
                .andExpect(status().isNotFound());

        verify(recipeRepository, never()).deleteById(any());
    }
}
