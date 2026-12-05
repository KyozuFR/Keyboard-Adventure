package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.FrozenAttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

import java.util.List;

public class IceEnemyDecorator extends EnemyDecorator{

    public IceEnemyDecorator(Enemy enemyDecorator) {
        super(enemyDecorator);
    }

    @Override 
    public void attack(Entity entity){
        entity.changeAttackStrategy(new FrozenAttackStrategy(entity));
    }

    @Override
    public List<EnemyType> getTypes() {
        List<EnemyType> type = super.getTypes();
        type.add(EnemyType.SNOW);
        return type;
    }
}
