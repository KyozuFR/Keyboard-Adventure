package fr.ubordeaux.ao.keyboardadventure.utils;

import fr.ubordeaux.ao.mazing.Scene;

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
