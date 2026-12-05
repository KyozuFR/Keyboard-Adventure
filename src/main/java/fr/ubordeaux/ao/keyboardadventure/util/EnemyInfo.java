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
    public EnemyInfo(int health, String word, List<EnemyType> type) {
        this.health = health;
        this.word = word;
        this.type = type;
    }

    // Getters
    public int getHealth() {
        return health;
    }

    public String getWord() {
        return word;
    }

    public List<EnemyType> getType() {
        return type;
    }
}
