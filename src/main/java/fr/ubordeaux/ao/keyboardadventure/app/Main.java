package fr.ubordeaux.ao.keyboardadventure.app;

import javax.swing.SwingUtilities;

import fr.ubordeaux.ao.keyboardadventure.controller.BagOfCommands;
import fr.ubordeaux.ao.keyboardadventure.controller.Controller;
import fr.ubordeaux.ao.keyboardadventure.controller.KeyboardController;
import fr.ubordeaux.ao.keyboardadventure.util.DonjonType;
import fr.ubordeaux.ao.keyboardadventure.model.Model;
import fr.ubordeaux.ao.keyboardadventure.view.GameView;

/**
 * Entry point of the game.
 */
public final class Main {

    /**
     * Launch the game in the Swing thread.
     * @param args the command line arguments, not used.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showScene);
    }

    /**
     * Create the model, the view and the controllers and link them together. Then start the hub
     * and the thread which executes the commands.
     */
    private static void showScene() {

        Model model = new Model();
        GameView view = new GameView();
        Controller controller = new Controller(view, model);
        KeyboardController keyboardController = new KeyboardController(controller);

        view.getPanel().addKeyListener(keyboardController);
        view.getPanel().setFocusable(true);
        model.addObserver(view);

        model.startHub();

        // Thread Controller
        Thread thread_command = new Thread(BagOfCommands.INSTANCE);
        thread_command.start();

        // Thread main = View
    }
}

