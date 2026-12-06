package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

import java.util.List;

/**
 * Reverse the word of the enemy, to make it harder to type.
 */
public class ReverseEnemyDecorator extends EnemyDecorator {

    // Constructors :

    /**
     * Create an enemy whose word is reversed.
     * @param enemy the enemy to be decorated.
     */
    ReverseEnemyDecorator(Enemy enemy){
        super(enemy);
        reverseWord();
    }

    // Methods :

    /**
     * Set another word for the enemy and reverse it.
     */
    @Override
    public void generateWord() {
        super.generateWord();
        reverseWord();
    }

    /**
     * Reverse the current word of the enemy.
     */
    private void reverseWord(){
        this.setWord(new StringBuilder(this.getWord()).reverse().toString());
    }

    /**
     * Get the types of the decorated enemy and add the jungle type.
     * @return the list of types of the enemy.
     */
    @Override
    public List<EnemyType> getTypes() {
        List<EnemyType> type = super.getTypes();
        type.add(EnemyType.JUNGLE);
        return type;
    }
}
