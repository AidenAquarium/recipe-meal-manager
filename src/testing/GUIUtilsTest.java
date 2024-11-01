package testing;

import static org.junit.jupiter.api.Assertions.*;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import org.junit.jupiter.api.Test;

import utilities.GUIUtils;

class GUIUtilsTest
{

  @Test
  void test()
  {
    JButton button = GUIUtils.createIconButton(new ImageIcon("icons/add_24dp_434343.png"));
    assertNotNull(button);
  }

}
