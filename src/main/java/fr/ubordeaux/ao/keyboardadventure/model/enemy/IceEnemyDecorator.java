package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.FrozenAttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.model.debuff.Debuff;
import fr.ubordeaux.ao.keyboardadventure.utils.EnemyType;

public class IceEnemyDecorator extends EnemyDecorator{

    public IceEnemyDecorator(Enemy enemyDecorator) {
        super(enemyDecorator);
        System.out.println("ice");
    }

    @Override 
    public void attack(Entity entity){
        entity.changeAttackStrategy(new FrozenAttackStrategy(entity));
    }

    @Override
    public EnemyType getType(){
        return EnemyType.SNOW;
    }
}
