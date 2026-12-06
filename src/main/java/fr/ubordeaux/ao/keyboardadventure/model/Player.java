package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.BaseAttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.model.debuff.Debuff;

import java.util.List;

/**
 * Represents the player of the game.
 */
public class Player extends EntityConcrete {

    // Properties :
    private String currentWord;
    private boolean isFroozen = false;
    
    // Constructor :

    /**
     * Create a player with an empty word.
     * @param health the initial and maximum health of the player.
     * @param Damage the damage of the attacks of the player.
     */
    public Player(int health,int Damage) {
        super(health,Damage);
        this.currentWord = "";
    }

    @Override
    public void hurt(int damage){
        super.hurt(damage);
        // System.out.println("Player took " + damage + " damage");
        // System.out.println("current life: " + this.health);
    }
    // Methods :

    /**
     * Make the player write a character.
     * @param ch the character to be written.
     */
    public void writeChar(char ch) {
        currentWord += ch;
    }

    /**
     * Erase the last character of the current word.
     */
    public void eraseChar() {
        if(currentWord == null || currentWord.isEmpty()) {
            return;
        }
        currentWord = currentWord.substring(0, currentWord.length()-1);
    }

    /**
     * Get the word of the player and reset it.
     * @return the current word of the player.
     */
    public String submitWord() {
        String result = currentWord;
        currentWord = "";
        return result;
    }

    /**
     * Reset the health, the word and the attack strategy of the player.
     */
    @Override
    public void reset() {
        super.reset();
        currentWord = "";
        changeAttackStrategy(new BaseAttackStrategy(this));
    }

    /**
     * Get the word of the player.
     * @return the word of the player.
     */
    public String getCurrentWord(){
        return currentWord;
    }
}

