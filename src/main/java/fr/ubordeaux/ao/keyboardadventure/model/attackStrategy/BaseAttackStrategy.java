package fr.ubordeaux.ao.keyboardadventure.model.attackStrategy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;

/**
 * Represents the base attack strategy, which simply hurts the entity attacked.
 */
public class BaseAttackStrategy implements AttackStrategy {
    private Entity owner;

    /**
     * Create the base attack strategy of an entity.
     * @param owner the entity which uses this strategy.
     */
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
