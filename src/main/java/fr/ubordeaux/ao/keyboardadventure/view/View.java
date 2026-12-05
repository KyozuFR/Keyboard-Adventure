package fr.ubordeaux.ao.keyboardadventure.view;

import javax.swing.*;
import java.util.concurrent.TimeUnit;

/**
 * Represents the view of our MVC structure.
 */
public abstract class View {

    public static void sleep(int ms) {
        try {
            TimeUnit.MILLISECONDS.sleep(ms);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public abstract boolean isRunning();

    public JButton getHubButton() {
        return null;
    }
}
