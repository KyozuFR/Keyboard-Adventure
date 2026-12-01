package fr.ubordeaux.ao.keyboardadventure.app;
import fr.ubordeaux.ao.keyboardadventure.controller.BagOfCommands;
import fr.ubordeaux.ao.keyboardadventure.controller.Controller;
import fr.ubordeaux.ao.keyboardadventure.controller.KeyboardController;
import fr.ubordeaux.ao.keyboardadventure.model.DonjonState;
import fr.ubordeaux.ao.keyboardadventure.model.Hub;
import fr.ubordeaux.ao.keyboardadventure.model.Model;
import fr.ubordeaux.ao.keyboardadventure.view.GameView;
import fr.ubordeaux.ao.keyboardadventure.view.HubView;

import javax.swing.*;

/**
 * Exemple minimal : un sol en pierre et un personnage animé.
 */
public final class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showScene);
    }

    private static void showScene() {

        Model model = new Model();
        //GameView view = new GameView();
        Hub hub = model.startHub();
        HubView hubview = new HubView();
        Controller controller = new Controller(hubview, model);
        KeyboardController keyboardController = new KeyboardController(controller);

        hubview.getPanel().addKeyListener(keyboardController);
        hubview.getPanel().setFocusable(true);
        model.addObserver(hubview);

        Thread thread_command = new Thread(BagOfCommands.INSTANCE);
        thread_command.start();
    }
}

