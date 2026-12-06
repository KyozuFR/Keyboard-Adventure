package fr.ubordeaux.ao.keyboardadventure.model.debuff;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;

/**
 * Represents a negative effect on an entity.
 */
public interface Debuff {
    /**
     * Apply the effect on an entity.
     * @param entity the entity which suffers the effect.
     */
    void applyEffect(Entity entity);
}
