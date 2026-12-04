package fr.ubordeaux.ao.keyboardadventure.model.attackStrategy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;

public class FrozenAttackStrategy extends BaseAttackStrategy{

    private int freezeCount = 2;

    public FrozenAttackStrategy(Entity owner){
        super(owner);
    }

    @Override
    public void attack(Entity entity,int damage){
        if(Math.random() < 0.5){
            System.out.println("cant attack");
            freezeCount--;
            if(freezeCount == 0){
                System.out.println("reset strat");
                resetStrategy();
            }
        }
        else{
            super.attack(entity, damage);
        }
    }
    
}
