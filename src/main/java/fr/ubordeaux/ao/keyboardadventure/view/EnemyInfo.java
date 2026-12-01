package fr.ubordeaux.ao.keyboardadventure.view;

public class EnemyInfo {

    // Properties :
    private int health;
    private String word;
    private double scale;


    // Constructors :
    public EnemyInfo(int health, String word, double scale) {
        this.health = health;
        this.word = word;
        this.scale = scale;
    }

    // Getters
    public int getHealth() {
        return health;
    }

    public String getWord() {
        return word;
    }

    public double getScale() {
        return scale;
    }
}
