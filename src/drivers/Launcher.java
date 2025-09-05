package drivers;  // match the package of MainWindow

import gui.MainWindow;

public class Launcher {
    public static void main(String[] args) {
        // Create the MainWindow instance
        MainWindow mainWindow = new MainWindow(args);

        // Run it in a thread since MainWindow implements Runnable
        new Thread(mainWindow).start();
    }
}
