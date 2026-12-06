package fr.ubordeaux.ao.keyboardadventure.model;

public class EndDonjonState implements  ModelState{
    private Model model;

    public EndDonjonState(Model model) {
        this.model = model;
    }

    @Override
    public void submitWord() {
        model.startHub();
    }

    @Override
    public void typeChar(char c) {
        return;
    }

    @Override
    public void eraseChar() {
        return;
    }
}
