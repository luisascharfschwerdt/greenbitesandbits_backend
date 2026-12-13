package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Testet den REST-Endpunkt GET /recipes.
 * MockMvc schickt "simulierte" HTTP-Anfragen an den Controller,
 * ohne dass ein echter Server gestartet werden muss.
 */
@WebMvcTest(RecipeController.class)
class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getRecipesReturnsStatusOk() throws Exception {
        mockMvc.perform(get("/recipes"))
                .andExpect(status().isOk());
    }

    @Test
    void getRecipesReturnsAllRecipesAsJson() throws Exception {
        mockMvc.perform(get("/recipes"))
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].title").value("Overnight Oats"))
                .andExpect(jsonPath("$[0].ingredients", hasSize(3)))
                .andExpect(jsonPath("$[1].author").value("Luisa"));
    }

    @Test
    void everyRecipeHasTitleAndValidRating() throws Exception {
        mockMvc.perform(get("/recipes"))
                .andExpect(jsonPath("$[*].title").isNotEmpty())
                .andExpect(jsonPath("$[?(@.rating < 1 || @.rating > 5)]", hasSize(0)));
    }
}
