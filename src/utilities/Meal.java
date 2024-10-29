package utilities;

import java.util.List;
import java.util.ArrayList;

/**
 * Meal Class.
 * 
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public class Meal implements Cuisine
{
  private String name;
  private List<Cuisine> cuisines;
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
   * Adding cuisine for the meal.
   * 
   * @param cuisine
   *          the name of the meal that is getting added
   */
  public void addCuisine(final Cuisine cuisine)
  {
    cuisines.add(cuisine);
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
      if (cuisines.get(i).equals(cuisine))
      {
        cuisines.remove(i);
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

}
