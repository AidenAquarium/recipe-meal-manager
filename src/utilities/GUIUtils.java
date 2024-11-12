package utilities;

import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JButton;

public class GUIUtils {

  private GUIUtils() {
    
  }
	/**
	 * Method for creating a JButton with a desired Icon.
	 * 
	 * @param icon The icon to use on the JButton
	 * @return a JButton that uses the provided Icon.
	 */
	public static JButton createIconButton(ImageIcon icon) {
		JButton button = new JButton(icon);
		button.setBorderPainted(false);
		button.setFocusPainted(false);
		button.setContentAreaFilled(false);
		button.setPreferredSize(new Dimension(icon.getIconWidth(), icon.getIconHeight()));

		return button;
	}
	
  
}
