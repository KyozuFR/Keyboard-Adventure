package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.view.EnemyInfo;

import java.util.List;

public interface Subject {

    void addObserver(Observer o);

    void removeObserver(Observer o);

    void notifyObservers();

}
