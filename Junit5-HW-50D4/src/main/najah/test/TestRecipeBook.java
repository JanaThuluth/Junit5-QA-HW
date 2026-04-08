package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;

@DisplayName("Tests RecipeBook")
public class TestRecipeBook {

    RecipeBook recipeBook;
    Recipe recipe1;
    Recipe recipe2;

    @BeforeEach
    void setUp() {
        recipeBook = new RecipeBook();

        recipe1 = new Recipe();
        recipe1.setName("Espresso");

        recipe2 = new Recipe();
        recipe2.setName("Latte");
    }

    @Test
    @DisplayName("Test valid GetPecipes")
    void TC_valid_getRecipes() {
        assertNotNull(recipeBook.getRecipes());
        assertEquals(4, recipeBook.getRecipes().length);
    }

    @Test
    @DisplayName("Test valid add recipe ")
    void TC_valid_addRecipe() {
        boolean result = recipeBook.addRecipe(recipe1);

        assertTrue(result);
        assertEquals("Espresso", recipeBook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("Test invalid add recipe")
    void TC_invalid_addRecipe() {
        Recipe duplicate = new Recipe();
        duplicate.setName("Espresso");

        boolean firstAdd = recipeBook.addRecipe(recipe1);
        boolean secondAdd = recipeBook.addRecipe(duplicate);

        assertTrue(firstAdd);
        assertFalse(secondAdd);
    }

    @Test
    @DisplayName("Test invalid2 addRecipe")
    void TC_invalid2_addRecipe() {
        Recipe r1 = new Recipe();
        r1.setName("A");

        Recipe r2 = new Recipe();
        r2.setName("B");

        Recipe r3 = new Recipe();
        r3.setName("C");

        Recipe r4 = new Recipe();
        r4.setName("D");

        Recipe r5 = new Recipe();
        r5.setName("E");

        assertTrue(recipeBook.addRecipe(r1));
        assertTrue(recipeBook.addRecipe(r2));
        assertTrue(recipeBook.addRecipe(r3));
        assertTrue(recipeBook.addRecipe(r4));

        boolean result = recipeBook.addRecipe(r5);

        assertFalse(result);
        assertEquals("D", recipeBook.getRecipes()[3].getName());
    }

    @Test
    @DisplayName("Test valid deleteRecipe")
    void TC_valid_deleteRecipe() {
        recipeBook.addRecipe(recipe1);

        String deletedName = recipeBook.deleteRecipe(0);

        assertEquals("Espresso", deletedName);
        assertNotNull(recipeBook.getRecipes()[0]);
    }

    @Test
    @DisplayName("Test invalid deleteRecipe")
    void TC_invalid_deleteRecipe() {
        String deletedName = recipeBook.deleteRecipe(0);

        assertNull(deletedName);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName(" Test valid deleteRecipe-parmetrized")
    void TC_valid_deleteRecipeParameterized(int index) {
        Recipe r = new Recipe();
        r.setName("Recipe" + index);
        recipeBook.getRecipes()[index] = r;

        String deletedName = recipeBook.deleteRecipe(index);

        assertEquals("Recipe" + index, deletedName);
        assertNotNull(recipeBook.getRecipes()[index]);
    }

    @Test
    @DisplayName("Test valid editRecipe")
    void TC_valid_editRecipe() {
        recipeBook.addRecipe(recipe1);

        String oldName = recipeBook.editRecipe(0, recipe2);

        assertEquals("Espresso", oldName);
        assertEquals("", recipeBook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("Test invalid editRecipe ")
    void TC_invalid_editRecipe() {
        String result = recipeBook.editRecipe(0, recipe2);

        assertNull(result);
    }

    @Test
    @DisplayName("Test timeout addRecipe")
    @Timeout(1)
    void  TC_valid_timeout_addRecipe(){
        assertTrue(recipeBook.addRecipe(recipe1));
    }

    @Test
    @DisplayName("Test invalid deleteRecipe out of bounds")
    void TC_invalid2_deleteRecipe() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            recipeBook.deleteRecipe(10);
        });
   
    }
    } 