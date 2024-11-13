package utilities;

import java.awt.Dimension;
import java.awt.Image;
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
  public static JButton createIconButton(ImageIcon icon)
  {
    // Scale the icon to a smaller size (for example, 16x16 pixels)
    Image scaledImage = icon.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
    ImageIcon scaledIcon = new ImageIcon(scaledImage);

    // Create the button with the scaled icon
    JButton button = new JButton(scaledIcon);
    button.setBorderPainted(false);
    button.setFocusPainted(false);
    button.setContentAreaFilled(false);

    // Set the button’s preferred size, matching the scaled icon size
    button.setPreferredSize(new Dimension(scaledIcon.getIconWidth(), scaledIcon.getIconHeight()));

    return button;
  }

  /**
   * Method for return Locale of user.
   * 
   * @return true
   */
  public static boolean getUserLocale()
  {
    Locale defaultLocale = Locale.getDefault();
    String languageCode = defaultLocale.getLanguage();
    String countryCode = defaultLocale.getCountry();

    if (languageCode.equals("es") && countryCode.equals("MX"))
    {
      Locale.setDefault(Locale.of("es", "MX"));
      return true;
    }

    if (languageCode.equals("it") && countryCode.equals("IT"))
    {
      Locale.setDefault(Locale.ITALY);
      return true;
    }

    Locale.setDefault(Locale.US);
    return true;

  }

}
