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

    @Override
    public void attack(Entity entity) {
        System.out.println(this.getClass().toString() + attackStrategy.getClass().toString());
        attackStrategy.attack(entity,attack);
    }

    @Override
    public void hurt(int damage) {
        health -= damage;
        if(health <= 0) {
            die();
        }
    }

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
