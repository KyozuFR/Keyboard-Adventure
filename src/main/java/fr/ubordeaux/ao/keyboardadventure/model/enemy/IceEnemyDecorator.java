package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.FrozenAttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.model.debuff.Debuff;

public class IceEnemyDecorator extends EnemyDecorator{

    public  IceEnemyDecorator(Enemy enemyDecorator) {
        super(enemyDecorator);
    }

    @Override 
    public void attack(Entity entity){
        entity.changeAttackStrategy(new FrozenAttackStrategy(entity));
    }
}
