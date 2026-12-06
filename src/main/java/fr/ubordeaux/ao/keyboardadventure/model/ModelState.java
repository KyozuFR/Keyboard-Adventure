package fr.ubordeaux.ao.keyboardadventure.model;

/**
 * Represents a state of the model (design pattern state). Each state reacts differently to the
 * keyboard.
 */
public interface ModelState {
    /**
     * Submit the word of the player.
     */
    void submitWord();

    /**
     * Make the player type a character.
     * @param c the character typed.
     */
    void typeChar(char c);

    /**
     * Make the player erase the last character.
     */
    void eraseChar();
}
