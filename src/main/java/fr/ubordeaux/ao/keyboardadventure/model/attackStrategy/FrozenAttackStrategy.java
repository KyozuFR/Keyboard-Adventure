package fr.ubordeaux.ao.keyboardadventure.model.attackStrategy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;

/**
 * Represents the attack strategy of a frozen entity, whose attacks can fail.
 */
public class FrozenAttackStrategy extends BaseAttackStrategy{

    private int freezeCount = 2;

    /**
     * Create the attack strategy of a frozen entity.
     * @param owner the entity which is frozen.
     */
    public FrozenAttackStrategy(Entity owner){
        super(owner);
    }

    /**
     * Attack an entity, with a 50% chance to fail. At the second failure, the owner goes back to
     * the base attack strategy.
     * @param entity the entity to be attacked.
     * @param damage the damage of the attack.
     */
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
