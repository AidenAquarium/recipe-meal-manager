package utilities;

import java.util.List;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * Meal Class.
 * 
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public class Meal implements Cuisine, Serializable
{
  private static final long serialVersionUID = 1L;
  private String name;
  private List<Recipe> cuisines;
  private int numServes;

  /**
   * The constructor for the meal.
   * 
   * @param name
   *          the name of the meal
   */
  public Meal(final String name)
  {
    this.name = name;
    this.cuisines = new ArrayList<>();
    numServes = 0;
  }

  /**
   * The getter for the name.
   * 
   * @return the name of the meal
   */
  public String getName()
  {
    return name;
  }

  /**
   * The getter for the cuisines.
   * 
   * @return the list of the cuisines in the meal
   */
  public List<Recipe> getCuisines()
  {
    return cuisines;
  }

  /**
   * Adding cuisine for the meal.
   * 
   * @param cuisine
   *          the name of the meal that is getting added
   */
  public void addCuisine(final Cuisine cuisine)
  {
    cuisines.add((Recipe)cuisine);
    updateNumServes();// updates the numServes automatically
  }

  /**
   * Removing cuisine for the meal.
   * 
   * @param cuisine
   *          the name of the meal that is getting removed
   * @return if the cuisine was removed
   */
  public boolean removeCuisine(final Cuisine cuisine)
  {
    for (int i = 0; i < cuisines.size(); i++)
    {
      if (cuisines.get(i).compareTo(cuisine) == 0)
      {
        cuisines.remove(i);
        updateNumServes();
        return true;
      }
    }
    return false;
  }

  @Override
  public void setName(final String name)
  {
    this.name = name;
  }

  @Override
  public int getNumServes()
  {
    return numServes;
  }

  /**
   * Updates the numServes by going through all the recipes.
   */
  private void updateNumServes()
  {
    int count = 0;
    for (Cuisine cuisine : cuisines)
    {
      count += cuisine.getNumServes();
    }
    numServes = count;
  }

  /**
   * The toString for Meal objects.
   * 
   * @return the string of the meal
   */
  public String toString()
  {
    return name;
  }
  
  public double getCalories()
  {
    double totalCalories = 0;
    for (Recipe recipe : cuisines)
    {
      totalCalories += recipe.getCalories();
    }
    return totalCalories;
  }

  @Override
  public int compareTo(final Cuisine o)
  {
    if (!(o instanceof Meal))
    {
      return -1;
    }
    Meal other = (Meal) o;
    if (other.getName().equals(name))
    {
      if (other.getNumServes() == numServes)
      {
        if (other.cuisines.equals(cuisines))
        {
          return 0;
        }
      }
    }
    return 1;
  }

}
