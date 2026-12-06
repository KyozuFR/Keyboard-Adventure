package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.util.DonjonType;

/**
 * Represents the state of the model in the hub: the word typed is the name of the level to launch.
 */
public class HubState implements ModelState{

    private Model model;
    private Player player;

    /**
     * Create the state of the hub.
     * @param model the model which launches the donjons.
     * @param player the player of the game.
     */
    public HubState(Model model, Player player) {
        this.model = model;
        this.player = player;
    }

    /**
     * Launch the donjon named by the word of the player, if it exists. The word is erased in all
     * cases.
     */
    @Override
    public void submitWord() {
        String word = player.submitWord();
        DonjonType type = DonjonType.fromLevel(word);
        if (type!=null) {
            model.launchDonjon(type);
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
