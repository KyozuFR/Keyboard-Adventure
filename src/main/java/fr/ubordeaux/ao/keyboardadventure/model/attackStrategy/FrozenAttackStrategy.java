package fr.ubordeaux.ao.keyboardadventure.model.attackStrategy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;

public class FrozenAttackStrategy extends BaseAttackStrategy{

    private int FreezeCount = 3;
    public FrozenAttackStrategy(Entity owner){
        super(owner);
    }

    @Override
    public void attack(Entity entity,int damage){
        if(Math.random()%(double)2 > 0){
            FreezeCount--;
            if(FreezeCount == 0){
                Entity owner = this.getOwner();
                AttackStrategy attackStrategy = new BaseAttackStrategy(owner);
                owner.changeAttackStrategy(attackStrategy);
            
            }
        }
        else{
            super.attack(entity, damage);
        }
    }
    
}
