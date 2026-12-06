package fr.ubordeaux.ao.keyboardadventure.model;

public interface ModelState {
    void submitWord();

    void typeChar(char c);

    void eraseChar();
}
