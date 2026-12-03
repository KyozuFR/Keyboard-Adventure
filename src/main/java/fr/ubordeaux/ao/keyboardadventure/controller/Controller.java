package fr.ubordeaux.ao.keyboardadventure.controller;

import fr.ubordeaux.ao.keyboardadventure.model.Model;
import fr.ubordeaux.ao.keyboardadventure.view.View;

public class Controller {

    // Properties :
    private View view;
    private Model model;
    private BagOfCommands commands;

    // Constructors :
    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        this.commands = BagOfCommands.INSTANCE;
    }

    // Methods :
    public void submitWord() {
        if(view.isRunning()) {
            commands.add(() -> {
                model.submitWord();
            });
        }
    }

    public void typeChar(char c) {
        if(view.isRunning()) {
            commands.add(() -> {
                model.typeChar(c);
            });
        }
    }

    public void eraseChar() {
        if(view.isRunning()) {
            commands.add(() -> {
                model.eraseChar();
            });
        }
    }
}
