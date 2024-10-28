package testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utilities.*;

public class StepTest
{

  private Step defaultStep;
  private Step customStep;
  private Ingredient ingredient;
  private Utensil utensil;

  @BeforeEach
  public void setUp()
  {
    ingredient = new Ingredient();
    utensil = new Utensil("Test");

    defaultStep = new Step();

    customStep = new Step(ingredient, utensil, "Mix", "Mix all ingredients", 1);
  }

  @Test
  public void testDefaultConstructor()
  {
    assertNotNull(defaultStep.getIngredients());
    assertNotNull(defaultStep.getUtensils());
    assertEquals("No Action", defaultStep.getAction());
    assertEquals("No Details", defaultStep.getDetails());
    assertEquals(0, defaultStep.getPosition());
  }

  @Test
  public void testParameterizedConstructor()
  {
    assertEquals(ingredient, customStep.getIngredients());
    assertEquals(utensil, customStep.getUtensils());
    assertEquals("Mix", customStep.getAction());
    assertEquals("Mix all ingredients", customStep.getDetails());
    assertEquals(1, customStep.getPosition());
  }

  @Test
  public void testGetIngredients()
  {
    assertEquals(ingredient, customStep.getIngredients());
  }

  @Test
  public void testGetUtensils()
  {
    assertEquals(utensil, customStep.getUtensils());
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
    Step step1 = new Step(null, null, "", "", 1);
    Step step2 = new Step(null, null, "", "", 3);
    Step step3 = new Step(null, null, "", "", 1);

    // Compare when this step should come first
    assertTrue(step1.compareTo(step2) < 0);
    // Compare when steps are in the same position
    assertEquals(0, step1.compareTo(step3));
    // Compare when this step should come after
    assertTrue(step2.compareTo(step1) > 0);
  }
  
  public void testToString() {
    String resultCustom = "Mix beef test Mix all ingredients";
    String resultDefault = "No Action beef test No Details";
    assertEquals(customStep.toString(), resultCustom);
    assertEquals(defaultStep.toString(), resultDefault);

    
  }
}
