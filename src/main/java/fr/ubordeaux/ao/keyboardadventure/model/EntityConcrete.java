package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.AttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.BaseAttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.model.debuff.Debuff;

/**
 * First abstract implementation of Entity to factorize code.
 */
public abstract class EntityConcrete implements Entity {

    // Properties :
    private final int maxHealth;
    private int health;
    private int attack;
    private  boolean isAlive = true;
    private AttackStrategy attackStrategy;

    // Constructor :

    /**
     * Create an entity with the base attack strategy.
     * @param health the initial and maximum health of the entity.
     * @param attack the damage of the attacks of the entity.
     */
    public EntityConcrete(int health, int attack ) {
        this.attackStrategy = new BaseAttackStrategy(this);
        this.health = health;
        this.maxHealth = health;
        this.attack = attack;
    }

    // Methods :
    @Override 
    public void changeAttackStrategy(AttackStrategy attackStrategy){
        this.attackStrategy = attackStrategy;
    }

    @Override
    public void addDebuff(Debuff debuff){
        debuff.applyEffect(this);
    }

    /**
     * Attack another entity with the current attack strategy.
     * @param entity the entity to be attacked.
     */
    @Override
    public void attack(Entity entity) {
        attackStrategy.attack(entity,attack);
    }

    /**
     * Make entity take damage. The entity dies when it has no health left.
     * @param damage the damage to be taken.
     */
    @Override
    public void hurt(int damage) {
        health -= damage;
        if(health <= 0) {
            die();
        }
    }

    /**
     * Restore all the health of the entity and make it alive again.
     */
    @Override
    public void reset() {
        health = maxHealth;
        isAlive = true;
    }

    @Override
    public boolean isAlive(){
        return isAlive;
    }

    @Override
    public void die() {
        isAlive = false;
    }

    @Override
    public int getHealth() {
        return health;
    }
}
