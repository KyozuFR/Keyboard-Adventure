package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.debuff.FireDebuff;
import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

/**
 * Represents a projectile.
 */
public class Projectile extends ConcreteEnemy {

    // Constants :
    //stinky
    static final int DAMAGE = 1;

    // Constructors :

    /**
     * Create a fireball.
     */
    public Projectile() {
        super(1, DAMAGE, EnemyType.FIREBALL);
    }

    // Methods :

    /**
     * Hurt the entity and make it burn. The projectile dies after its attack.
     * @param entity the entity to be attacked.
     */
    @Override
    public void attack(Entity entity) {
        entity.hurt(DAMAGE);
        entity.addDebuff(new FireDebuff());
        die();
    }
}
