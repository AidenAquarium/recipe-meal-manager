package utilities;

import java.awt.Dimension;
import java.util.Locale;

import javax.swing.ImageIcon;
import javax.swing.JButton;

public class GUIUtils
{

  private GUIUtils()
  {

  }

  /**
   * Method for creating a JButton with a desired Icon.
   * 
   * @param icon
   *          The icon to use on the JButton
   * @return a JButton that uses the provided Icon.
   */
  public static JButton createIconButton(final ImageIcon icon)
  {
    JButton button = new JButton(icon);
    button.setBorderPainted(false);
    button.setFocusPainted(false);
    button.setContentAreaFilled(false);
    button.setPreferredSize(new Dimension(icon.getIconWidth(), icon.getIconHeight()));

    return button;
  }

  /**
   * Method for return Locale of user.
   * 
   * @return the locale of the user with US as the default.
   */
  public static Locale getUserLocale()
  {
    Locale defaultLocale = Locale.getDefault();
    String languageCode = defaultLocale.getLanguage();
    String countryCode = defaultLocale.getCountry();

    if (languageCode.equals("es") && countryCode.equals("MX"))
      return Locale.of("es", "MX");

    if (languageCode.equals("it") && countryCode.equals("IT"))
      return Locale.of("it", "IT");

    return Locale.of("en", "US");
  }

}
