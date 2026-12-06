package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.util.DonjonType;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyInfo;

import java.util.List;

/**
 * Represents an observer, notified by a subject when the game changes (design pattern observer).
 */
public interface Observer {

    /**
     * Method to be called for a general update, without more information.
     */
    void update();

    /**
     * Method to be call when you start a donjon.
     * @param type type of the donjon.
     * @param playerHealth initial health of the player.
     */
    void updateStartDonjon(DonjonType type, int playerHealth);

    /**
     * Method to be call when the donjon is over.
     */
    void updateEndDonjon();

    /**
     * Method to be call when you start a battle
     * @param enemyInfos information of enemies of the battle.
     */
    void updateStartBattle(List<EnemyInfo> enemyInfos);

    /**
     * Method to be call when an enemy is dead.
     * @param index index of the enemy concerned.
     */
    void updateEnemyDeath(int index);

    /**
     * Method to be call when an enemy attack.
     * @param index index of the enemy concern
     * @param newHealth new health of the player
     */
    void updateEnemyAttack(int index, int newHealth);

    /**
     * Method to be call when an enemy is hit.
     * @param index index of the enemy concern.
     * @param newHealth new health of this enemy.
     * @param newWord new word of this enemy.
     */
    void updateEnemyHit(int index, int newHealth, String newWord);

    /**
     * Method to be call when the player attack.
     */
    void updatePlayerAttack();

    /**
     * Method to be call when the player is updating the word.
     * @param word the new word of the player.
     */
    void updateWord(String word);

    /**
     * Method to be call when enemies arrive on the scene. Warning : you do not have
     * to use this method when you start of battle, you can use notifyStartBattleObservers.
     * @param infos information of these enemies.
     */
    void updateAddEnemies(List<EnemyInfo> infos);

    /**
     * Method to be called when you start the hub.
     * @param level names of the levels of the hub.
     * @param playerHealth initial health of the player.
     */
    void updateStartHub(List<String> level, int playerHealth);
}
