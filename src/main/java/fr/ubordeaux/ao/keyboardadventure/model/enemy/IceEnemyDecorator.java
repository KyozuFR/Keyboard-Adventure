package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.FrozenAttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

import java.util.List;

/**
 * Add a capability to the enemy of freezing the player during the battle.
 */
public class IceEnemyDecorator extends EnemyDecorator{

    /**
     * Create an ice enemy.
     * @param enemyDecorator the enemy to be decorated.
     */
    public IceEnemyDecorator(Enemy enemyDecorator) {
        super(enemyDecorator);
    }

    /**
     * Freeze the entity instead of hurting it.
     * @param entity the entity to be frozen.
     */
    @Override 
    public void attack(Entity entity){
        entity.changeAttackStrategy(new FrozenAttackStrategy(entity));
    }

    /**
     * Get the types of the decorated enemy and add the snow type.
     * @return the list of types of the enemy.
     */
    @Override
    public List<EnemyType> getTypes() {
        List<EnemyType> type = super.getTypes();
        type.add(EnemyType.SNOW);
        return type;
    }
}
