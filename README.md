# GreenBites and Bits - WebTech Projekt

Team 03: Candela Orellana, Luisa Scharfschwerdt

Lecturer: Ms. Nahid Taherkhani, 2. Zug, 2. Gruppe

## Deutsch

### Projektbeschreibung
GreenBites and Bits ist eine Web-Plattform, auf der Studierende schnelle und gesunde Rezepte teilen können. 
Wer zwischen Arbeit und Vorlesungen wenig Zeit hat, findet hier einfache Ideen, um besser zu essen. 
Nutzer*innen können Rezepte ansehen, hinzufügen und löschen. Geplant sind außerdem Benutzerkonten und Bewertungen.

### Tech-Stack
- Backend: Java 25, Spring Boot 4, Gradle
- Frontend: Vue.js, Node.js, Vite
- Datenbank: PostgreSQL

### Milestone 1 (M1)
- Entity-Klasse: Recipe
- GET-Route: /recipes

### Tests & CI
- Tests mit JUnit 5 und MockMvc: `src/test/java/com/example/demo/RecipeControllerTest.java`
- Tests lokal ausführen: `./gradlew test`
- GitHub Actions (`.github/workflows/backend-tests.yml`) führt die Tests bei jedem Push und Pull Request auf `main` automatisch aus.

## English

### Project Description
GreenBites and Bits is a web platform where students can share quick and healthy recipes. 
For anyone with little time between work and lectures, it offers simple ideas to eat better. 
Users can view, add and delete recipes. User accounts and ratings are also planned.

### Tech Stack
- Backend: Java 25, Spring Boot 4, Gradle
- Frontend: Vue.js, Node.js, Vite
- Database: PostgreSQL

### Milestone 1 (M1)
- Entity class: Recipe
- GET route: /recipes

### Tests & CI
- Tests with JUnit 5 and MockMvc: `src/test/java/com/example/demo/RecipeControllerTest.java`
- Run tests locally: `./gradlew test`
- GitHub Actions (`.github/workflows/backend-tests.yml`) runs the tests automatically on every push and pull request to `main`.
