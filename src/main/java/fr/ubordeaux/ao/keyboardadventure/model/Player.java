package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.debuff.Debuff;

import java.util.List;

public class Player extends EntityConcrete {

    // Properties :
    private String currentWord;
    private boolean isFroozen = false;
    
    // Constructor :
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
    public void writeChar(char c){
        if(isFroozen) {
            isFroozen = false;
            return;
        }
        currentWord += c;
    }



    public void eraseChar() {
        if(currentWord == null || currentWord.isEmpty()) {
            return;
        }
        currentWord = currentWord.substring(0, currentWord.length()-1);
    }

    public String submitWord() {
        String result = currentWord;
        currentWord = "";
        return result;
    }

    public String getCurrentWord(){
        return currentWord;
    }
}

