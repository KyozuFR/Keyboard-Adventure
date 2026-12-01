package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import java.util.Timer;
import java.util.TimerTask;

import fr.ubordeaux.ao.keyboardadventure.model.EntityConcrete;
import fr.ubordeaux.ao.keyboardadventure.model.debuff.FireDebuff;
import fr.ubordeaux.ao.keyboardadventure.model.Entity;
public class Projectile extends ConcreteEnemy {

    // Constants :
    static final long DELAY = 5000; //ms
    //stinky
    static final int DAMAGE = 1;

    // Constructors :
    public Projectile() {
        super(1, DAMAGE);
    }

    // Methods :
    @Override
    public void attack(Entity entity) {
        entity.hurt(DAMAGE);
        entity.addDebuff(new FireDebuff());
        die();
    }

    @Override
    public EnemyType getType() {
        return EnemyType.FIREBALL;
    }
}
