package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.AttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.model.debuff.Debuff;

/**
 * Represents an entity of the game.
 */
public interface Entity {

    /**
     * Make entity attack another entity.
     * @param entity the entity who be attacked.
     */
    void attack(Entity entity);

    /**
     * Make entity take damage
     */
    void hurt(int damage);

    /**
     * Reset entity health
     */
    void reset();

    /**
     * Get health of entity.
     */
    int getHealth();

    /**
     * Compute if the entity is alive
     */
    boolean isAlive();

    /**
     * Make entity is alive to false
     */
    void die();

    /**
     * Add a debuff to the entity
     */
    void addDebuff(Debuff debuff);

    void changeAttackStrategy(AttackStrategy attackStrategy);
}
