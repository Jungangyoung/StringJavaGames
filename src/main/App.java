
package main;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.net.URL;

public class App {
    public static void main(String[] args) throws Exception {

        System.setProperty("sun.java2d.d3d", "false");
        System.setProperty("sun.java2d.noddraw", "true");
        System.setProperty("sun.java2d.opengl", "false");

        System.out.println("Hello it's me, String!");
        System.out.println("Java version: " + System.getProperty("java.version"));

        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Remedy");

        // Load the application icon from the JAR resources
        URL iconURL = App.class.getResource("/resources/app.png");

        if (iconURL == null) {
            throw new IllegalStateException("Cannot find /resources/app.png");
        }

        ImageIcon icon = new ImageIcon(iconURL);
        window.setIconImage(icon.getImage());

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);
        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.setupGame();
        gamePanel.startGameThread();
    }
}
