package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.util.DonjonType;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyInfo;

import java.util.List;

/**
 * Represents a subject, which notifies its observers when the game changes (design pattern observer).
 */
public interface Subject {

    /**
     * Add an observer to be notified.
     * @param o the observer to be added.
     */
    void addObserver(Observer o);

    /**
     * Remove an observer, so that it is no longer notified.
     * @param o the observer to be removed.
     */
    void removeObserver(Observer o);

    /**
     * Method to be called for a general update, without more information.
     */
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

    /**
     * Method to be called when you start the hub.
     * @param level names of the levels of the hub.
     * @param playerHealth initial health of the player.
     */
    void notifyStartHubObservers(List<String> level, int playerHealth);

}
