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
public class Utensil implements Serializable, Comparable<Object>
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
  
  /**
   * Compares the names of utensils.
   * 
   * Returns -1 if:
   * The other object isn't a utensil.
   * 
   * The name of this instance of utensil is after
   * the other alphabetically.
   * 
   * Has the same alphabetical order, but has a smaller length.
   * 
   * Returns 0 if: 
   * They are even (the same word)
   * 
   * Returns 1 if:
   * This instance of utensil is before the other alphabetically
   * 
   * This instance of utensil has the same alphabetical order, but has a larger
   * length.
   * 
   * @param o Object to be compared to.
   * @return -1/0/1
   */
  public int compareTo(final Object o)
  {
    // Utensil Instance Check
    if (!(o instanceof Utensil)) 
      return -1;
    
    /*
     * Run through all the chars and return if one of the chars
     * is less then or greater than.
     */
    Utensil otherCast = (Utensil) o;
    for (int i = 0; i < name.length(); i++) 
    {
      if (i < otherCast.getName().length()
          && name.charAt(i) > otherCast.getName().charAt(i)) 
        return 1;
      else if (i < otherCast.getName().length()
          && name.charAt(i) < otherCast.getName().charAt(i)) 
        return -1;
    }
    
    /*
     * Check the lengths and return according to javadoc.
     */
    int returnInt = 0;
    if (name.length() > otherCast.getName().length()) 
      returnInt = -1;
    else if (name.length() < otherCast.getName().length())
      returnInt = 1;
    
    return returnInt;
  }
}

