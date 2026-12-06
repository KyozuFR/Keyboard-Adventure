package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.util.DonjonType;

public class HubState implements ModelState{

    private Model model;
    private Player player;

    public HubState(Model model, Player player) {
        this.model = model;
        this.player = player;
    }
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
