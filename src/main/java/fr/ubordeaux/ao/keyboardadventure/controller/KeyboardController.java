package fr.ubordeaux.ao.keyboardadventure.controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Represents our keyboard controller to add commands according to the key that
 * the user press.
 */
public class KeyboardController extends KeyAdapter{

    // Properties :
    private Controller controller;

    // Constructors :
    public KeyboardController(Controller controller) {
        super();
        this.controller = controller;
    }

    // Methods :
    @Override
    public void keyPressed(KeyEvent key) {
        char c = key.getKeyChar();
        if (c == '\n') {
            controller.submitWord();
        } else if (c == '\b') {
            controller.eraseChar();
        } else {
            controller.typeChar(c);
        }
    }
}
