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
     * @param damage the damage to be taken.
     */
    void hurt(int damage);

    /**
     * Reset entity health
     */
    void reset();

    /**
     * Get health of entity.
     * @return the health of the entity.
     */
    int getHealth();

    /**
     * Compute if the entity is alive
     * @return true if the entity is alive.
     */
    boolean isAlive();

    /**
     * Make entity is alive to false
     */
    void die();

    /**
     * Add a debuff to the entity
     * @param debuff the debuff to be added.
     */
    void addDebuff(Debuff debuff);

    /**
     * Change the attack strategy of the entity.
     * @param attackStrategy the new attack strategy of the entity.
     */
    void changeAttackStrategy(AttackStrategy attackStrategy);
}
