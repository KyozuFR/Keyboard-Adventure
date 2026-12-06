package fr.ubordeaux.ao.keyboardadventure.model;

/**
 * Represents the state of the model when a donjon is over: the player can only go back to the hub.
 */
public class EndDonjonState implements  ModelState{
    private Model model;

    /**
     * Create the state of the end of a donjon.
     * @param model the model which starts the hub.
     */
    public EndDonjonState(Model model) {
        this.model = model;
    }

    /**
     * Go back to the hub.
     */
    @Override
    public void submitWord() {
        model.startHub();
    }

    /**
     * Do nothing: there is no word to type when the donjon is over.
     * @param c the character typed, not used.
     */
    @Override
    public void typeChar(char c) {
        return;
    }

    /**
     * Do nothing: there is no word to erase when the donjon is over.
     */
    @Override
    public void eraseChar() {
        return;
    }
}
