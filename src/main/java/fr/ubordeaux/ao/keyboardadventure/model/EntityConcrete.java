package fr.ubordeaux.ao.keyboardadventure.model;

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

    // Constructor :
    public EntityConcrete(int health, int attack) {
        this.health = health;
        this.maxHealth = health;
        this.attack = attack;
    }

    // Methods :

    @Override
    public void addDebuff(Debuff debuff){
        debuff.applyEffect(this);
    }

    @Override
    public void attack(Entity entity) {
        entity.hurt(attack);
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
