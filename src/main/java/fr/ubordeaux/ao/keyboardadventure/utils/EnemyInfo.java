package fr.ubordeaux.ao.keyboardadventure.utils;

/**
 * Contains all information on enemy that the view must have to work.
 */
public class EnemyInfo {

    // Properties :
    private int health;
    private String word;
    private EnemyType type;


    // Constructors :
    public EnemyInfo(int health, String word, EnemyType type) {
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

    public EnemyType getType() {
        return type;
    }
}
