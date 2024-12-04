package utilities;

import java.util.List;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * Steps Class.
 * 
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public class Step implements Serializable
{
  private static final long serialVersionUID = 1L;
  private List<Ingredient> ingredient;
  private Utensil destinationUtensil;
  private Utensil ingredientUntensil = null;
  private String action;
  private String details;
  private int position;
  private int timing;

  /**
   * Default Constructor for Step objects.
   */
  public Step()
  {
    this.ingredient = new ArrayList<>();
    this.ingredient.add(new Ingredient());
    this.destinationUtensil = new Utensil("NaU");
    this.action = "No Action";
    this.details = "";
    this.position = 0;
    this.timing = -1;
  }

  /**
   * Constructor for Step objects.
   * 
   * @param ingredient
   *          Name of the ingredient used
   * @param details
   *          Details of the step
   * @param destinationUtensil
   *          the utensil used in the step
   * @param action
   *          the action performed
   * @param position
   *          the position of the step in time to others
   * @param timing
   *          the timing of the step
   * 
   * @throws IllegalArgumentException
   *           Throws if any argument is null or empty.
   */
  public Step(final Ingredient ingredient, final Utensil destinationUtensil, final String action,
      final String details, final int position, final int timing)
  {
    this.ingredient = new ArrayList<>();
    this.ingredient.add(ingredient);
    this.destinationUtensil = destinationUtensil;
    this.action = action;
    this.details = details;
    this.position = position;
    this.timing = timing;
  }

  /**
   * Constructor for Step objects.
   * 
   * @param sourceUtensil
   *          Name of the ingredient used
   * @param details
   *          Details of the step
   * @param destinationUtensil
   *          the utensil used in the step
   * @param action
   *          the action performed
   * @param position
   *          the position of the step in time to others
   * @param timing
   *          the timing of the step and how long it is going to take
   * 
   * @throws IllegalArgumentException
   *           Throws if any argument is null or empty.
   */
  public Step(final Utensil sourceUtensil, final Utensil destinationUtensil, final String action,
      final String details, final int position, final int timing)
  {
    this.ingredient = sourceUtensil.getIngredients();
    this.ingredientUntensil = sourceUtensil;
    this.destinationUtensil = destinationUtensil;
    this.action = action;
    this.details = details;
    this.position = position;

    this.timing = timing;
  }

  /**
   * The getter for the ingredients.
   * 
   * @return the ingredients of the step
   */
  public List<Ingredient> getIngredients()
  {
    return ingredient;
  }

  /**
   * The getter for the Utensil.
   * 
   * @return the Utensil of the step
   */
  public Utensil getUtensil()
  {
    return destinationUtensil;
  }

  /**
   * Getter for ingredient utensil.
   * 
   * @return ingredient utensil
   */
  public Utensil getIngredientUtensil()
  {
    return ingredientUntensil;
  }

  /**
   * The getter for the action.
   * 
   * @return the action of the step
   */
  public String getAction()
  {
    return action;
  }

  /**
   * The getter for the details.
   * 
   * @return the details of the step
   */
  public String getDetails()
  {
    return details;
  }

  /**
   * The getter for the position.
   * 
   * @return the position of the step
   */
  public int getPosition()
  {
    return position;
  }

  /**
   * The getter for the timing.
   * 
   * @return the position of the step
   */
  public int getTiming()
  {
    return timing;
  }

  /**
   * Constructor for Step objects.
   * 
   * @param newPosition
   *          the new position the step is getting set to
   */
  public void setPostion(final int newPosition)
  {
    this.position = newPosition;
  }

  /**
   * Constructor for Step objects.
   * 
   * @param other
   *          the other step
   * 
   * @return the difference of positions of the step
   */
  public int compareTo(final Step other)
  {
    return position - ((Step) other).position;
  }
  // position - other.position
  // if this Step has a lower position (which means it must be performed first) this method will
  // return negative
  // this is so that Steps can be compared such that a Step with position 1 will be "less" than a
  // Step with position 2

  /**
   * The toString for Step objects.
   * 
   * @return the string of the step
   */
  public String toString()
  {
    String ingredientString = "";
    if (ingredientUntensil != null)
    {
      ingredientString = ingredientUntensil.toString().toUpperCase();
    }
    else
    {
      ingredientString = ingredient.get(0).toString();
    }
    String space = " ";
    String timingStr = "";
    if (timing != -1)
    {
      timingStr = space + timing + "";
    }
    return action + space + ingredientString + space + destinationUtensil.toString() + space
        + details;
  }

}
