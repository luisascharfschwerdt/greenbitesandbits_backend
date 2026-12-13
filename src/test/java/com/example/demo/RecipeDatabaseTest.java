package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Testet den ganzen Weg mit einer echten (Test-)Datenbank:
 * POST speichert ein Rezept, danach liefert GET es wieder aus.
 * In den Tests läuft statt Postgres eine H2-Datenbank im Arbeitsspeicher
 * (siehe src/test/resources/application.properties).
 */
@SpringBootTest
@AutoConfigureMockMvc
class RecipeDatabaseTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RecipeRepository recipeRepository;

    @Test
    void starterRecipesAreInTheDatabase() {
        assertTrue(recipeRepository.count() >= 3);
    }

    @Test
    void postedRecipeIsStoredAndReturnedByGet() throws Exception {
        long before = recipeRepository.count();

        mockMvc.perform(post("/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title": "Chili sin Carne", "description": "Beans and veggies",
                                 "ingredients": ["Beans", "Corn"], "prepTimeMinutes": 30,
                                 "author": "Candela", "rating": 5}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber());

        assertEquals(before + 1, recipeRepository.count());

        mockMvc.perform(get("/recipes"))
                .andExpect(jsonPath("$[?(@.title == 'Chili sin Carne')].author").value("Candela"));
    }
}
