package fr.ubordeaux.ao.keyboardadventure.view;

import javax.swing.*;
import java.util.concurrent.TimeUnit;

/**
 * Represents the view of our MVC structure.
 */
public abstract class View {

    /**
     * Make the current thread wait.
     * @param ms the duration of the wait, in milliseconds.
     * @throws RuntimeException if the thread is interrupted during the wait.
     */
    public static void sleep(int ms) {
        try {
            TimeUnit.MILLISECONDS.sleep(ms);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Compute if the view is running. The player can only play when it is running.
     * @return true if the view is running.
     */
    public abstract boolean isRunning();

    /**
     * Get the button to go back to the hub.
     * @return the button, or null if the view does not have one.
     */
    public JButton getHubButton() {
        return null;
    }
}
