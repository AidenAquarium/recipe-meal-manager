package testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import utilities.Ingredient;
import utilities.Substitution;
import utilities.Unit;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SubstitutionTest {

    private Substitution substitution;
    private Ingredient primary;
    private Ingredient sugar;
    private Ingredient honey;
    private Ingredient butter;

    @BeforeEach
    public void setUp() {
        primary = new Ingredient("SALT", "fine grain", 1.0, Unit.CUP);
        sugar = new Ingredient("SUGAR", "granulated", 2.0, Unit.CUP);
        honey = new Ingredient("HONEY", "raw", 0.5, Unit.CUP);
        butter = new Ingredient("BUTTER", "unsalted", 1.0, Unit.POUND);
        substitution = new Substitution(primary);
    }

    @Test
    public void testInitialPrimaryIngredient() {
        assertEquals(primary, substitution.getPrimary(), "Primary ingredient should be the one set in the constructor.");
    }

    @Test
    public void testAddIngredient() {
        substitution.addIngredient(sugar);
        List<Ingredient> ingredients = substitution.getIngredients();
        assertTrue(ingredients.contains(sugar), "Ingredients should contain the added sugar.");
    }

    @Test
    public void testAddDuplicateIngredient() {
        substitution.addIngredient(sugar);
        substitution.addIngredient(sugar); // Add duplicate
        assertEquals(2, substitution.getIngredients().size(), "Duplicate ingredients should not be added.");
    }

    @Test
    public void testRemoveIngredient() {
        substitution.addIngredient(honey);
        substitution.remove(honey);
        assertFalse(substitution.getIngredients().contains(honey), "Ingredients should not contain honey after removal.");
    }

    @Test
    public void testSetPrimaryToExistingIngredient() {
        substitution.addIngredient(sugar);
        substitution.setPrimary(sugar);
        assertEquals(sugar, substitution.getPrimary(), "Primary ingredient should be updated to sugar.");
    }

    @Test
    public void testSetPrimaryToNonExistingIngredient() {
        substitution.setPrimary(butter);
        assertNotEquals(butter, substitution.getPrimary(), "Primary ingredient should not be updated to a non-existing ingredient.");
    }

    @Test
    public void testGetIngredients() {
        substitution.addIngredient(sugar);
        substitution.addIngredient(honey);
        List<Ingredient> ingredients = substitution.getIngredients();
        assertEquals(3, ingredients.size(), "Ingredients should include all added and primary ingredients.");
        assertTrue(ingredients.contains(primary), "Ingredients should include the primary ingredient.");
        assertTrue(ingredients.contains(sugar), "Ingredients should include sugar.");
        assertTrue(ingredients.contains(honey), "Ingredients should include honey.");
    }
}
