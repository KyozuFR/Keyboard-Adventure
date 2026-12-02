package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.utils.EnemyInfo;

import java.util.List;

public interface Subject {

    void addObserver(Observer o);

    void removeObserver(Observer o);

    void notifyObservers();

    void notifyStartBattleObservers(List<EnemyInfo> enemyInfos);

    void notifyStartDonjonObservers(int playerHealth);

    void notifyEndDonjonObservers();

    void notifyEnemyAttackObservers(int index, int newHealth);

    void notifyEnemyDeathObservers(int index);

    void notifyEnemyHitObservers(int i, int newHealth, String newWord);

    void notifyWordObservers();

    void notifyPlayerAttackObservers();

    void notifyAddEnemiesObservers(List<EnemyInfo> enemyInfos);

}
