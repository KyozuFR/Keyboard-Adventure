package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.utils.EnemyType;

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
    public String getWord() {
        return super.getWord();
    }

    @Override 
    public void attack(Entity entity){
      getBattle().addEnemy(new Projectile());
    }

    @Override
    public EnemyType getType() {
        return EnemyType.FIRE;
    }
}
