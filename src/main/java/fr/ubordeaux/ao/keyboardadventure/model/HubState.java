package fr.ubordeaux.ao.keyboardadventure.model;

public class HubState implements ModelState{

    private Hub hub;

    public HubState(Hub hub) {
        this.hub = hub;
    }
    @Override
    public void submitWord() {
        hub.submitWord();
    }

    @Override
    public void typeChar(char c) {
        hub.writeChar(c);
    }

    @Override
    public void eraseChar() {
        hub.eraseChar();

    }
}
