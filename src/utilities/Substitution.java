package utilities;

import java.util.ArrayList;
import java.util.List;

public class Substitution
{
  Ingredient primary;
  List<Ingredient> data;

  public Substitution(Ingredient primary)
  {
    this.primary = primary;
    this.data = new ArrayList<Ingredient>();
    this.data.add(primary);
  }

  public void addIngredient(Ingredient ingredient)
  {
    if (!this.data.contains(ingredient))
    {
      this.data.add(ingredient);
    }
  }

  public void remove(Ingredient ingredient)
  {
    this.data.remove(ingredient);
  }
  
  public void setPrimary(Ingredient ingredient) {
    if (this.data.contains(ingredient)) {
      this.primary = ingredient;
    }
  }

  public Ingredient getPrimary()
  {
    return this.primary;
  }
  
  public List<Ingredient> getIngredients(){
    return this.data;
  }

}
