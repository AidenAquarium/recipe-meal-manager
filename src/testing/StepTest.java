package testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utilities.*;

public class StepTest
{

  private Step defaultStep;
  private Step customStep;
  private Step utensilIngredientStep;
  private Ingredient ingredient;
  private Utensil utensil;

  @BeforeEach
  public void setUp()
  {
    ingredient = new Ingredient();
    utensil = new Utensil("test");
    utensil.addIngredient(ingredient);

    defaultStep = new Step();
    customStep = new Step(ingredient, utensil, "Mix", "Mix all ingredients", 1 , -1);
    utensilIngredientStep = new Step(utensil, utensil, "Mix", "Mix all ingredients", 1, -1);
  }

  @Test
  public void testDefaultConstructor()
  {
    assertNotNull(defaultStep.getIngredients());
    assertNotNull(defaultStep.getUtensil());
    assertEquals("No Action", defaultStep.getAction());
    assertEquals("", defaultStep.getDetails());
    assertEquals(0, defaultStep.getPosition());
  }

  @Test
  public void testParameterizedIngredientConstructor()
  {
    assertEquals(ingredient, customStep.getIngredients().get(0));
    assertEquals(utensil, customStep.getUtensil());
    assertEquals("Mix", customStep.getAction());
    assertEquals("Mix all ingredients", customStep.getDetails());
    assertEquals(1, customStep.getPosition());
  }
  
  @Test
  public void testParameterizedUtensilConstructor()
  {
    assertEquals(utensil.getIngredients(), utensilIngredientStep.getIngredients());
    assertEquals(utensil, utensilIngredientStep.getUtensil());
    assertEquals("Mix", utensilIngredientStep.getAction());
    assertEquals("Mix all ingredients", utensilIngredientStep.getDetails());
    assertEquals(1, utensilIngredientStep.getPosition());
  }

  @Test
  public void testGetIngredients()
  {
    assertEquals(ingredient, customStep.getIngredients().get(0));
  }

  @Test
  public void testGetUtensils()
  {
    assertEquals(utensil, customStep.getUtensil());
    assertEquals(utensil, utensilIngredientStep.getIngredientUtensil());
  }

  @Test
  public void testGetAction()
  {
    assertEquals("Mix", customStep.getAction());
  }

  @Test
  public void testGetDetails()
  {
    assertEquals("Mix all ingredients", customStep.getDetails());
  }

  @Test
  public void testGetPosition()
  {
    assertEquals(1, customStep.getPosition());
  }

  @Test
  public void testSetPosition()
  {
    customStep.setPostion(2);
    assertEquals(2, customStep.getPosition());
  }

  @Test
  public void testCompareTo()
  {
    Step step1 = new Step(utensil, null, "", "", 1, -1);
    Step step2 = new Step(utensil, null, "", "", 3, -1);
    Step step3 = new Step(utensil, null, "", "", 1, -1);

    // Compare when this step should come first
    assertTrue(step1.compareTo(step2) < 0);
    // Compare when steps are in the same position
    assertEquals(0, step1.compareTo(step3));
    // Compare when this step should come after
    assertTrue(step2.compareTo(step1) > 0);
  }
  
  @Test
  public void testToString() {
    String resultCustom = "Mix 1.0 pound (ground) beef test Mix all ingredients";
    String resultDefault = "No Action 1.0 pound (ground) beef NaU ";
    String resultUtensil = "Mix TEST test Mix all ingredients";
    assertEquals(customStep.toString(), resultCustom);
    assertEquals(defaultStep.toString(), resultDefault);
    assertEquals(utensilIngredientStep.toString(), resultUtensil);
    
  }
  
  @Test
  public void testUtensilRemove() {
   Ingredient testIngredient = new Ingredient("cinnamon", "ground",
        0.25, Unit.TEASPOONS);
    utensil.addIngredient(testIngredient);
    assertTrue(utensil.removeIngredient(testIngredient));
    assertFalse(utensil.removeIngredient(testIngredient));
  }
}
