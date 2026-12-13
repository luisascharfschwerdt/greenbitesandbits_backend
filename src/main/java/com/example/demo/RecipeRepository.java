package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Zugriff auf die Tabelle "recipe".
 * Spring erzeugt die Umsetzung automatisch, z. B. findAll() und save().
 * SQL müssen wir dafür nicht selbst schreiben.
 */
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
}
