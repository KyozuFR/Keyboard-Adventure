package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

import java.util.List;

/**
 * Add a capability to the enemy of creating a fireball during the battle.
 */
public class FireEnemyDecorator extends EnemyDecorator{
    EnemyBuilder Builder;
    public FireEnemyDecorator(Enemy enemy){
        super(enemy);
        Builder = EnemyBuilder.baseEnemy();
    }

    @Override 
    public void attack(Entity entity) {
        getBattle().addEnemy(new Projectile());
    }

    @Override
    public List<EnemyType> getTypes() {
        List<EnemyType> type = super.getTypes();
        type.add(EnemyType.FIRE);
        return type;
    }
}
