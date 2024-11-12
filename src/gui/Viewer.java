package gui;

public interface Viewer
{

  default void setup(String title)
  {
    initializeFrame(title);
    initializeComponents();
    layoutComponents();
  }

  private void initializeFrame(String title)
  {
  }

  private void initializeComponents()
  {
  }

  private void layoutComponents()
  {
  }
}
