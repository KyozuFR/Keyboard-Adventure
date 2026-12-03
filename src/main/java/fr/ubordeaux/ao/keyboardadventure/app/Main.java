package fr.ubordeaux.ao.keyboardadventure.app;

import javax.swing.SwingUtilities;

import fr.ubordeaux.ao.keyboardadventure.controller.BagOfCommands;
import fr.ubordeaux.ao.keyboardadventure.controller.Controller;
import fr.ubordeaux.ao.keyboardadventure.controller.KeyboardController;
import fr.ubordeaux.ao.keyboardadventure.model.DonjonType;
import fr.ubordeaux.ao.keyboardadventure.model.Model;
import fr.ubordeaux.ao.keyboardadventure.view.GameView;

import javax.swing.*;

public final class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showScene);
    }

    private static void showScene() {

        Model model = new Model();
        GameView view = new GameView();
        Controller controller = new Controller(view, model);
        KeyboardController keyboardController = new KeyboardController(controller);

        view.getPanel().addKeyListener(keyboardController);
        view.getPanel().setFocusable(true);
        model.addObserver(view);

        // Thread Model
        Thread thread = new Thread(() -> {
            model.startDonjon(DonjonType.NORMAL);
        });
        thread.start();

        // Thread Controller
        Thread thread_command = new Thread(BagOfCommands.INSTANCE);
        thread_command.start();

        // Thread main = View
    }
}

