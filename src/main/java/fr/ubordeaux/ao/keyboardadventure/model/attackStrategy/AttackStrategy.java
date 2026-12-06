package fr.ubordeaux.ao.keyboardadventure.model.attackStrategy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;

/**
 * Represents the way an entity attacks (design pattern strategy).
 */
public interface AttackStrategy {
    /**
     * Attack an entity.
     * @param entity the entity to be attacked.
     * @param damage the damage of the attack.
     */
    void attack(Entity entity,int damage);

    /**
     * Give the base attack strategy back to the entity which uses this strategy.
     */
    void resetStrategy();
}
