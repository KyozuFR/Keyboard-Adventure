package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Battle;
import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.AttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.model.debuff.Debuff;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

import java.util.List;

/**
 * Implementation of the design pattern decorator for enemy.
 */
public abstract class EnemyDecorator implements Enemy {

    // Properties :
    private final Enemy enemyDecorator;

    // Constructors :

    /**
     * Create a decorator.
     * @param enemyDecorator the enemy to be decorated.
     */
    public EnemyDecorator(Enemy enemyDecorator) {
        this.enemyDecorator = enemyDecorator;
    }

    // Methods :
    @Override
    public String getWord() {
        return enemyDecorator.getWord();
    }

    @Override
    public void attack(Entity entity) {
        enemyDecorator.attack(entity);
    }

    @Override
    public void hurt(int damage) {
        enemyDecorator.hurt(damage);
    }

    @Override
    public void reset() {
        enemyDecorator.reset();
    }

    @Override 
    public  void die(){
        enemyDecorator.die();
    }

    @Override
    public boolean isAlive(){
        return enemyDecorator.isAlive();
    }

    @Override
    public void addDebuff(Debuff debuff) {
        enemyDecorator.addDebuff(debuff);
    }

    @Override
    public int getHealth() {
        return enemyDecorator.getHealth();
    }

    @Override
    public void setBattle(Battle battle){
        enemyDecorator.setBattle(battle);
    }

    @Override
    public Battle getBattle(){
        return enemyDecorator.getBattle();
    }

    @Override
    public void generateWord(){
        enemyDecorator.generateWord();
    }

    @Override
    public void changeAttackStrategy(AttackStrategy attackStrategy){
        enemyDecorator.changeAttackStrategy(attackStrategy);
    }

    @Override 
    public List<EnemyType> getTypes() {
        return enemyDecorator.getTypes();
    }

    @Override
    public void setWord(String newWord){
        enemyDecorator.setWord(newWord);
    }
}
