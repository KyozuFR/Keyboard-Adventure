package fr.ubordeaux.ao.keyboardadventure.controller;

import fr.ubordeaux.ao.keyboardadventure.model.Model;
import fr.ubordeaux.ao.keyboardadventure.view.View;

/**
 * Represents the controller of our MVC structure.
 */
public class Controller {

    // Properties :
    private View view;
    private Model model;
    private BagOfCommands commands;

    // Constructors :

    /**
     * Create a controller which links a view and a model.
     * @param view the view of the game.
     * @param model the model of the game.
     */
    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        this.commands = BagOfCommands.INSTANCE;
    }

    // Methods :

    /**
     * Add a command to make the player submit the word.
     */
    public void submitWord() {
        if(view.isRunning()) {
            commands.add(() -> {
                model.submitWord();
            });
        }
    }

    /**
     * Add a command to make the player type a character.
     * @param c the character to be typed.
     */
    public void typeChar(char c) {
        if(view.isRunning()) {
            commands.add(() -> {
                model.typeChar(c);
            });
        }
    }

    /**
     * Add a command to make the player erase the last character of the word.
     */
    public void eraseChar() {
        if(view.isRunning()) {
            commands.add(() -> {
                model.eraseChar();
            });
        }
    }
}
