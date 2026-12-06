package fr.ubordeaux.ao.keyboardadventure.util;

import java.util.List;

/**
 * Contains all information on enemy that the view must have to work.
 */
public class EnemyInfo {

    // Properties :
    private int health;
    private String word;
    private List<EnemyType> type;


    // Constructors :

    /**
     * Create the information of an enemy.
     * @param health the health of the enemy.
     * @param word the word of the enemy.
     * @param type the list of types of the enemy.
     */
    public EnemyInfo(int health, String word, List<EnemyType> type) {
        this.health = health;
        this.word = word;
        this.type = type;
    }

    // Getters

    /**
     * Get the health of the enemy.
     * @return the health of the enemy.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Get the word of the enemy.
     * @return the word of the enemy.
     */
    public String getWord() {
        return word;
    }

    /**
     * Get the types of the enemy.
     * @return the list of types of the enemy.
     */
    public List<EnemyType> getType() {
        return type;
    }
}
