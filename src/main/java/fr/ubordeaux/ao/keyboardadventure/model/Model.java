package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.enemy.ConcreteEnemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.EnemyBuilder;

import java.util.ArrayList;
import java.util.List;

public class Model implements Subject {

    // Properties:
    private static List<Observer> observers;
    private ModelState currentState;

    // Constructors :
    public Model() {
        Model.observers = new ArrayList<>();
    }

    public void setState(ModelState state) {
        this.currentState = state;
    }

    // Methods :

    public void startDonjon(Player player, Donjon donjon) {
        setState(new DonjonState(donjon,player));
        donjon.run(player);
    }

    public Hub startHub(){
        Hub hub = new Hub(this);
        setState(new HubState(hub));
        return hub;
    }

    public void submitWord() {
        currentState.submitWord();
        notifyObservers();
    }

    public void typeChar(char c) {
        currentState.typeChar(c);
        notifyObservers();
    }

    public void eraseChar() {
        currentState.eraseChar();
        notifyObservers();
    }

    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public static void notifyStartBattleObservers(int n, List<String> labels) {
        for(Observer o : observers) {
            o.updateStartBattle(n, labels);
        }
    }

    @Override
    public void notifyObservers() {
        for(Observer o : observers) {
            o.update();
        }
    }
}
