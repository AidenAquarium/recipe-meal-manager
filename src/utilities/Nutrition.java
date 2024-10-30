package utilities;

/**
 * Nutrition Class.
 * 
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public enum Nutrition
{
  ALCOHOL(275, 0.79), ALMOND(601, 0.46), AMERICAN_CHEESE(440, 0.34), APPLE(44, 0.56), APPLE_JUICE(
      48, 1.04), BANANA(65, 0.56), BEAN(130, 0.77), BEEF(280, 1.05), BLACKBERRY(25,
          0.53), BLACK_PEPPER(255, 1.01), BREAD(240, 0.42), BROCCOLI(32, 0.37), BROWN_SUGAR(380,
              1.5), BUTTER(750, 0.91), CABBAGE(28, 0.36), CARROT(41,
                  0.64), CASHEW(553, 0.5), CAULIFLOWER(25, 0.27), CELERY(14, 0.61), // format holder
  CHEDDAR_CHEESE(440, 0.34), CHERRY(50, 1.02), CHICKEN(200, 1.04), CHOCOLATE(500, 1.33), CINNAMON(
      261, 0.45), COD(100, 0.58), CORN(130, 0.72), CORNFLAKE(370, 0.12), COTTAGE_CHEESE(98,
          0.96), CRAB(110, 0.61), CREME_DE_CACAO(275, 0.79), CUCUMBER(10, 0.67), EGG(150,
              0.6), FLOUR(364, 0.45), GARLIC(111, 0.32), GRAPEFRUIT(32, 0.33), GRAPE(62,
                  0.37), GRAPE_JUICE(60, 1.04), GREEN_BEAN(31, 0.53), HADDOCK(110, 0.58), HAM(240,
                      1.4), HONEY(280, 1.5), ICE_CREAM(180, 0.55), KIDNEY_BEAN(333, 0.79), LAMB(200,
                          1.3), LEMON(29, 0.77), LENTIL(116, 0.85), LETTUCE(15, 0.06), MACARONI(371,
                              1.31), MILK(70, 1.04), MUSHROOM(15, 1.17), OIL(900, 0.88), OLIVE(80,
                                  0.65), ONION(22, 0.74), ORANGE(30, 0.77), PAPRIKA(282,
                                      0.46), PASTA(371, 1.31), PEACH(30, 0.61), PEANUT(567,
                                          0.53), PEAR(16, 0.61), PEAS(148, 0.73), PEPPER(20,
                                              0.51), PINEAPPLE(40, 0.54), PLUM(39, 0.58), PORK(290,
                                                  0.7), RUM(275, 0.79), SALMON(180, 0.58), SALT(0,
                                                      1.38), SALTINE_CRACKERS(421, 0.43), SPAGHETTI(
                                                          371,
                                                          1.31), SPINACH(8, 0.08), STRAWBERRIES(30,
                                                              0.58), SUGAR(400, 0.95), SWEET_POTATO(
                                                                  86,
                                                                  0.65), SYRUP(260, 1.38), THYME(
                                                                      101, 0.46), TOMATO(20,
                                                                          0.67), WINE(83, 0.99);

  private int caloiresPer100Gram;
  private double gramPerMilliter;

  Nutrition(final int caloiresPer100Gram, final double gramPerMilliter)
  {
    this.caloiresPer100Gram = caloiresPer100Gram;
    this.gramPerMilliter = gramPerMilliter;
  }

  /**
   * Getter for the calories.
   * 
   * @return the int of the amount of calories per 100g
   */
  public int getCalories()
  {
    return caloiresPer100Gram;
  }

  /**
   * Getter for the calories.
   * 
   * @return the double of the amount of milliliters per 10g
   */
  public double getDensity()
  {
    return gramPerMilliter;
  }

  /**
   * Sees if the ingredient is supported.
   * 
   * @param name the name of the ingredients
   * 
   * @return the nutrition if the ingredient is supported
   */
  public static Nutrition contains(final String name)
  {
    for (Nutrition ingredient : Nutrition.values())
    {
      if (ingredient.name().equalsIgnoreCase(name))
      {
        return ingredient;
      }
    }
    return null;
  }

}
