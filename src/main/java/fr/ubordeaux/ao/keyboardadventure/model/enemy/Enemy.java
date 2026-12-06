package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Battle;
import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

import java.util.List;

/**
 * Represents an enemy of the game.
 */
public interface Enemy extends Entity {

    /**
     * Set another word for the enemy.
     */
    void generateWord();

    /**
     * Get the word of the enemy.
     * @return the word of the enemy.
     */
    String getWord();

    /**
     * Get the battle linked to this enemy.
     * @return the battle linked to this enemy.
     */
    Battle getBattle();

    /**
     * Set battle linked to this enemy.
     * @param battle the battle to be linked.
     */
    void setBattle(Battle battle);

    /**
     * Get the type of the enemy.
     * @return the list of types of the enemy.
     */
    List<EnemyType> getTypes();

    /**
     * Set the word of the enemy
     * @param newWord the new word of the enemy.
     */
    void setWord(String newWord);
}
