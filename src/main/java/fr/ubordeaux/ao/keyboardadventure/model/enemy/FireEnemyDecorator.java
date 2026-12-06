package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

import java.util.List;

/**
 * Add a capability to the enemy of creating a fireball during the battle.
 */
public class FireEnemyDecorator extends EnemyDecorator{
    EnemyBuilder Builder;

    /**
     * Create a fire enemy.
     * @param enemy the enemy to be decorated.
     */
    public FireEnemyDecorator(Enemy enemy){
        super(enemy);
        Builder = EnemyBuilder.baseEnemy();
    }

    /**
     * Add a fireball to the battle instead of hurting the entity.
     * @param entity the entity to be attacked, not used.
     */
    @Override 
    public void attack(Entity entity) {
        getBattle().addEnemy(new Projectile());
    }

    /**
     * Get the types of the decorated enemy and add the fire type.
     * @return the list of types of the enemy.
     */
    @Override
    public List<EnemyType> getTypes() {
        List<EnemyType> type = super.getTypes();
        type.add(EnemyType.FIRE);
        return type;
    }
}
