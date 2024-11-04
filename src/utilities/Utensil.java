package utilities;

import java.util.List;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * Utensil Class.
 * 
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public class Utensil implements Serializable
{
  private static final long serialVersionUID = 1L;
  private String name;
  private String details;
  private List<Ingredient> ingredients;

  
  /**
   * Constructor for utensil objects.
   * 
   * @param name
   *          Name of the utensil
   */
  public Utensil(final String name)
  {
    this.name = name;
    this.details = "";
    this.ingredients = new ArrayList<>();
  }
  /**
   * Constructor for utensil objects.
   * 
   * @param name
   *          Name of the utensil
   * @param details
   *          the details of the utensil
   */
  public Utensil(final String name, final String details)
  {
    this.name = name;
    this.details = details;
    this.ingredients = new ArrayList<>();
  }
  
  /**
   * The getter for the ingredients list.
   * 
   * @return ingredient the ingredient in the utensil
   */
  public List<Ingredient> getIngredients()
  {
    return ingredients;
  }
  
  /**
   * The getter for the name.
   * 
   * @return name of the utensil
   */
  public String getName()
  {
    return name;
  }
  
  /**
   * The getter for the ingredients list.
   * 
   * @return details of the utensil
   */
  public String getDetails()
  {
    return details;
  }

  /**
   * The toString for utensil objects.
   * 
   * @param ingredient
   *          the ingredient in the utensil
   */
  public void addIngredient(final Ingredient ingredient)
  {
    this.ingredients.add(ingredient);
  }

  /**
   * The toString for utensil objects.
   * 
   * @param ingredient
   *          the ingredient in the utensil
   * 
   * @return if it was removed or not
   */
  public boolean removeIngredient(final Ingredient ingredient)
  {
    for (int i = 0; i < ingredients.size(); i++)
    {
      if (ingredients.get(i).equals(ingredient))
      {
        ingredients.remove(i);
        return true;
      }
    }
    return false;
  }

  /**
   * The toString for utensil objects.
   * 
   * @return the string of the utensil
   */
  public String toString()
  {
    String detailsString = "";
    if (!details.equals(""))
    {
      detailsString = " (" + details + ")";
    }
    return name + detailsString;
  }
}

