package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.util.DonjonType;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyInfo;

import java.util.List;

public interface Subject {

    void addObserver(Observer o);

    void removeObserver(Observer o);

    void notifyObservers();


    /**
     * Method to be call when you start a donjon.
     * @param type type of the donjon.
     * @param playerHealth initial health of the player.
     */
    void notifyStartDonjonObservers(DonjonType type, int playerHealth);

    /**
     * Method to be call when the donjon is over.
     */
    void notifyEndDonjonObservers();

    /**
     * Method to be call when you start a battle
     * @param enemyInfos information of enemies of the battle.
     */
    void notifyStartBattleObservers(List<EnemyInfo> enemyInfos);

    /**
     * Method to be call when an enemy attack.
     * @param index index of the enemy concern
     * @param newHealth new health of the player
     */
    void notifyEnemyAttackObservers(int index, int newHealth);

    /**
     * Method to be call when an enemy is dead.
     * @param index index of the enemy concerned.
     */
    void notifyEnemyDeathObservers(int index);

    /**
     * Method to be call when an enemy is hit.
     * @param index index of the enemy concern.
     * @param newHealth new health of this enemy.
     * @param newWord new word of this enemy.
     */
    void notifyEnemyHitObservers(int index, int newHealth, String newWord);

    /**
     * Method to be call when the player is updating the word.
     */
    void notifyWordObservers();

    /**
     * Method to be call when the player attack.
     */
    void notifyPlayerAttackObservers();

    /**
     * Method to be call when enemies arrive on the scene. Warning : you do not have
     * to use this method when you start of battle, you can use notifyStartBattleObservers.
     * @param enemyInfos information of these enemies.
     */
    void notifyAddEnemiesObservers(List<EnemyInfo> enemyInfos);

    void notifyStartHubObservers(List<String> level, int playerHealth);

}
