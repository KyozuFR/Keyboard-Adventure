package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyInfo;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a battle between the player and enemies.
 */
public class Battle {

    // Constants :
    private static final long PERIOD = 7; // Attack delay in s

    // Properties :
    private Subject subject;
    private Player player;
    private List<Enemy> enemies;
    private List<Enemy> enemiesWaitingRoom = new ArrayList<>();
    private long clock;
    private long prevDateTime;
    private boolean action;


    // Constructor :

    /**
     * Create a battle.
     * @param subject the subject which notifies the observers of the battle.
     * @param enemies the enemies of the battle, in a list that can be modified.
     */
    public Battle(Subject subject, List<Enemy> enemies) {
        this.subject = subject;
        this.enemies = enemies;
        this.clock = 0;
        this.prevDateTime = System.currentTimeMillis();
        this.action = false;
    }

    // Methods :

    /**
     * Run the battle
     * @param player the player of the battle
     */
    public void run(Player player) {
        this.player = player;
        start();
        while(!isOver() || action) {
            processClock();
        }
    }

    /**
     * Reset all battle properties. Must be call before each run.
     */
    private void start() {
        // Restore enemies health
        for(Enemy enemy : enemies) {
            enemy.setBattle(this);
            enemy.reset();
        }

        // Reset timer
        clock = 0;
        prevDateTime = System.currentTimeMillis();
    }

    /**
     * Compute if battle is over
     * @return true if battle is over
     */
    public boolean isOver() {

        // Condition de défaite (le joueur est vaincu)
        if(!player.isAlive()) {
            System.out.println("Défaite du joueur !");
            return true;
        }

        // Condition de victoire (tous les ennemy sont vaincus)
        int count = 0;
        for(Enemy enemy : enemies) {
            if (!enemy.isAlive()) {
                count++;
            }
        }
        return count == enemies.size();
    }

    /**
     * Awake all enemies wich are waiting to be added.
     */
    private void enemiesAwake() {
        enemies.addAll(enemiesWaitingRoom);
        enemiesWaitingRoom.clear();
    }

    /**
     * Make all enemies attack the player.
     */
    private void enemiesAttack() {
        for (int i = 0; i < enemies.size(); i++) {
            Enemy enemy = enemies.get(i);
            if(enemy.isAlive()) {
                enemy.attack(player);
                subject.notifyEnemyAttackObservers(i, player.getHealth());
            }
        }
        enemiesAwake();
    }

    /**
     * Submit the word of player to attack enemies.
     */
    public void playerSubmit() {
        action = true;
        String word = player.submitWord();

        for(int i = 0; i < enemies.size(); i++) {

            Enemy enemy = enemies.get(i);
            if(enemy.isAlive() && word.compareTo(enemy.getWord()) == 0) {
                player.attack(enemy);
                subject.notifyPlayerAttackObservers();

                if(!enemy.isAlive()) {
                    subject.notifyEnemyDeathObservers(i);
                }
                else {
                    enemy.generateWord();
                    subject.notifyEnemyHitObservers(i, enemy.getHealth(), enemy.getWord());
                }
            }
        }
        action = false;
    }

    /**
     * Process timer of enemies for the battle.
     */
    private void processClock() {
        long currentDateTime = System.currentTimeMillis();
        clock += currentDateTime - prevDateTime;
        prevDateTime = currentDateTime;

        if(clock >= PERIOD * 1000) {
            this.enemiesAttack();
            clock = 0;
        }
    }

    /**
     * Get enemies of the battle.
     * @return a list of enemies
     */
    public List<Enemy> getEnemies() {
        return enemies;
    }

    /**
     * Add an enemy in the battle.
     * @param enemy the enemy to be added.
     */
    public void addEnemy(Enemy enemy) {
        enemy.setBattle(this);
        enemiesWaitingRoom.add(enemy);

        // Notify view
        EnemyInfo info = new EnemyInfo(enemy.getHealth(), enemy.getWord(), enemy.getTypes());
        subject.notifyAddEnemiesObservers(List.of(info));
    }
}
