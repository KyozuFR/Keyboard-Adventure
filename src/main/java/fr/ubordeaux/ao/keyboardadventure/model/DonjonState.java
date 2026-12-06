package fr.ubordeaux.ao.keyboardadventure.model;

public class DonjonState implements  ModelState{

    private Donjon donjon;
    private Player player;

    public DonjonState(Donjon donjon, Player player) {
        this.donjon = donjon;
        this.player = player;
    }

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
