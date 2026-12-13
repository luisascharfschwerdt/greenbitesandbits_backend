package com.example.demo;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.List;

/**
 * Ein Rezept. Durch @Entity wird daraus eine Tabelle "recipe" in der Datenbank.
 */
@Entity
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // die Datenbank vergibt die ID selbst
    private Long id;

    private String title;
    private String description;

    @ElementCollection // Zutaten landen in einer eigenen Tabelle "recipe_ingredients"
    private List<String> ingredients = new ArrayList<>();

    private int prepTimeMinutes;
    private String author;
    private int rating;

    // Leerer Konstruktor: braucht JPA (Datenbank) und Jackson (JSON)
    public Recipe() {
    }

    public Recipe(String title, String description, List<String> ingredients,
                  int prepTimeMinutes, String author, int rating) {
        this.title = title;
        this.description = description;
        this.ingredients = new ArrayList<>(ingredients);
        this.prepTimeMinutes = prepTimeMinutes;
        this.author = author;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }

    public int getPrepTimeMinutes() { return prepTimeMinutes; }
    public void setPrepTimeMinutes(int prepTimeMinutes) { this.prepTimeMinutes = prepTimeMinutes; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
}
