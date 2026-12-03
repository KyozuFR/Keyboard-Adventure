package fr.ubordeaux.ao.keyboardadventure.model.attackStrategy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;

public class BaseAttackStrategy implements AttackStrategy {
    private Entity owner;
    public BaseAttackStrategy(Entity owner){
        this.owner = owner;
    }

    @Override
    public void attack(Entity entity,int damage) {
        entity.hurt(damage);
    }
    
    @Override
    public void resetStrategy(){
        this.owner.changeAttackStrategy(new BaseAttackStrategy(owner));
    }
}
