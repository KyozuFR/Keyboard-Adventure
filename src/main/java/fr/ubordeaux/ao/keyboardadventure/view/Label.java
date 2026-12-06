package fr.ubordeaux.ao.keyboardadventure.view;

import javax.swing.*;
import java.awt.*;

/**
 * Represents a label of our view.
 */
public class Label extends JLabel {

    // Constructors :

    /**
     * Create a label.
     * @param text the text of the label.
     * @param fontsize the font size of the text.
     */
    public Label(String text, int fontsize) {
        super(text);
        setOpaque(true);
        setBackground(Color.WHITE);
        setForeground(Color.BLACK);
        setFont(new Font("Calibri", Font.BOLD, fontsize));
    }

    /**
     * Create an empty label with the default font size.
     */
    public Label() {
        this("", 21);
    }
}
