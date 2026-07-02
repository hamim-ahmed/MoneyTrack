import ui.frame.LoginFrame;
import util.ApplicationInitializer;

import javax.swing.*;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Application Entry Point
 * ------------------------------------------------------------
 */
public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(

                        UIManager.getSystemLookAndFeelClassName()

                );

            } catch (Exception ignored) {
            }

            ApplicationInitializer.initialize();

            LoginFrame loginFrame = new LoginFrame();

            loginFrame.setVisible(true);

        });

    }

}