package utilities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Substitution class for handling storing and modifying substitution for a recipe.
 * 
 * @author Alston Knight
 * @version Sprint 3
 */
public class Substitution implements Serializable
{
  private static final long serialVersionUID = 1L;

  Ingredient primary;
  List<Ingredient> data;

  /**
   * Constructor for a substitution
   * 
   * @param primary
   *          The ingredient that is the default primary
   */
  public Substitution(Ingredient primary)
  {
    this.primary = primary;
    this.data = new ArrayList<Ingredient>();
    this.data.add(primary);
  }

  /**
   * Method for adding an ingredient to the list of ingredients
   * 
   * @param ingredient
   *          The ingredient to add
   */
  public void addIngredient(Ingredient ingredient)
  {
    if (!this.data.contains(ingredient))
    {
      this.data.add(ingredient);
    }
  }

  /**
   * Method for removing an ingredient from data
   * 
   * @param ingredient
   *          The ingredient to remove
   */
  public void remove(Ingredient ingredient)
  {
    this.data.remove(ingredient);
  }

  /**
   * Method for setting an ingredient as the primary
   * 
   * @param ingredient
   *          The ingredient to set as the primary
   */
  public void setPrimary(Ingredient ingredient)
  {
    if (this.data.contains(ingredient))
    {
      this.primary = ingredient;
    }
  }

  /**
   * Getter for the primary ingredient
   * 
   * @return the primary ingredient
   */
  public Ingredient getPrimary()
  {
    return this.primary;
  }

  /**
   * Getter for the substitutions list
   * 
   * @return the substitutions list
   */
  public List<Ingredient> getIngredients()
  {
    return this.data;
  }

}
