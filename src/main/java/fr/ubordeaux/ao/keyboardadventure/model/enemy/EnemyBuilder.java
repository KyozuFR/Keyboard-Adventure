package fr.ubordeaux.ao.keyboardadventure.model.enemy;


import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

/**
 * Implementation of the design pattern builder to create easily a decorated enemy.
 */
public class EnemyBuilder {

    // Properties :
    private Enemy enemy;

    // Constructors :

    /**
     * Create a builder.
     * @param enemy the enemy to be decorated.
     */
    private EnemyBuilder(ConcreteEnemy enemy) {
        this.enemy = enemy;
    }

    // Constructors

    /**
     * Start building a normal enemy.
     * @return a new builder.
     */
    public static EnemyBuilder baseEnemy() {
        return new EnemyBuilder(new ConcreteEnemy());
    }

    /**
     * Start building a boss, stronger than a normal enemy.
     * @return a new builder.
     */
    public static EnemyBuilder bossEnemy(){
        return new EnemyBuilder(new ConcreteEnemy(10, 2, EnemyType.BOSS));
    }

    /**
     * Decorate the enemy to reverse its word.
     * @return this builder.
     */
    public EnemyBuilder reverseEnemy() {
        this.enemy = new ReverseEnemyDecorator(enemy);
        return this;
    }

    /**
     * Decorate the enemy to make it throw fireballs.
     * @return this builder.
     */
    public EnemyBuilder fireEnemy(){
        this.enemy = new FireEnemyDecorator(enemy);
        return this;
    }

    /**
     * Decorate the enemy to make it freeze its target.
     * @return this builder.
     */
    public EnemyBuilder iceEnemy(){
        this.enemy = new IceEnemyDecorator(enemy);
        return this;
    }
    
    /**
     * Get the enemy built.
     * @return the enemy with all its decorators.
     */
    public Enemy build() {
        return enemy;
    }
}
