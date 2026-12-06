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

    /**
     * Create a keyboard controller.
     * @param controller the controller to be called when a key is pressed.
     */
    public KeyboardController(Controller controller) {
        super();
        this.controller = controller;
    }

    // Methods :

    /**
     * Call the controller according to the key: Enter submits the word, Backspace erases the last
     * character and the other keys type their character.
     * @param key the event of the key pressed.
     */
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
