package fr.ubordeaux.ao.keyboardadventure.model;

/**
 * Represents the state of the model during a donjon: the words typed attack the enemies.
 */
public class DonjonState implements  ModelState{

    private Donjon donjon;
    private Player player;

    /**
     * Create the state of a donjon.
     * @param donjon the donjon in progress.
     * @param player the player of the donjon.
     */
    public DonjonState(Donjon donjon, Player player) {
        this.donjon = donjon;
        this.player = player;
    }

    /**
     * Attack the enemies of the current battle with the word of the player. Do nothing if the
     * donjon is over.
     */
    @Override
    public void submitWord() {
        if (!donjon.isOver()) {
            donjon.getCurrentBattle().playerSubmit();
        }
    }

    @Override
    public void typeChar(char c) {
        player.writeChar(c);
    }

    @Override
    public void eraseChar() {
        player.eraseChar();
    }
}
