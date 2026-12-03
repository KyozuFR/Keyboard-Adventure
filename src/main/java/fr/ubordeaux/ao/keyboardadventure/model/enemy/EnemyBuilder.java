package fr.ubordeaux.ao.keyboardadventure.model.enemy;


/**
 * Implementation of the design pattern builder to create easily a decorated enemy.
 */
public class EnemyBuilder {

    // Properties :
    private Enemy enemy;

    // Constructors :
    private EnemyBuilder(ConcreteEnemy enemy) {
        this.enemy = enemy;
    }

    // Constructors
    public static EnemyBuilder baseEnemy() {
        return new EnemyBuilder(new ConcreteEnemy());
    }

    public static EnemyBuilder bossEnemy(){
        return new EnemyBuilder(new ConcreteEnemy(10, 2));
    }

    public EnemyBuilder reverseEnemy() {
        this.enemy = new ReverseEnemyDecorator(enemy);
        return this;
    }

    public EnemyBuilder fireEnemy(){
        //voir pour battle
        this.enemy = new FireEnemyDecorator(enemy);
        return this;
    }

    public EnemyBuilder iceEnemy(){
        this.enemy = new IceEnemyDecorator(enemy);
        return this;
    }
    
    public Enemy build(){
        return enemy;
    }
}
