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
    public Projectile() {
        super(1, DAMAGE, EnemyType.FIREBALL);
    }

    // Methods :
    @Override
    public void attack(Entity entity) {
        entity.hurt(DAMAGE);
        entity.addDebuff(new FireDebuff());
        die();
    }
}
