package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.EnemyType;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.Projectile;
import fr.ubordeaux.ao.keyboardadventure.view.EnemyEntity;
import fr.ubordeaux.ao.keyboardadventure.view.EnemyInfo;
import fr.ubordeaux.ao.mazing.view.entity.AnimatedEntity;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;

import java.util.ArrayList;
import java.util.List;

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
    public Battle(Subject subject, List<Enemy> enemies) {
        this.subject = subject;
        this.enemies = enemies;
        this.clock = 0;
        this.prevDateTime = System.currentTimeMillis();
        this.action = false;
    }

    // Methods :
    public void run(Player player) {
        this.player = player;
        start();
        while(!isOver() || action) {
            processClock();
        }
    }

    public void start() {
        // Restore enemies health
        for(Enemy enemy : enemies) {
            enemy.setBattle(this);
            enemy.reset();
        }

        // Reset timer
        clock = 0;
        prevDateTime = System.currentTimeMillis();
    }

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

    private void enemiesAwake() {
        // We awake all enemies which wait to be added
        enemies.addAll(enemiesWaitingRoom);
        enemiesWaitingRoom.clear();
    }

    public void enemiesAttack() {
        for (int i = 0; i < enemies.size(); i++) {
            Enemy enemy = enemies.get(i);
            if(enemy.isAlive()) {
                enemy.attack(player);
                subject.notifyEnemyAttackObservers(i, player.getHealth());
            }
        }
        enemiesAwake();
    }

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

    public void processClock() {
        long currentDateTime = System.currentTimeMillis();
        clock += currentDateTime - prevDateTime;
        prevDateTime = currentDateTime;

        if(clock >= PERIOD * 1000) {
            this.enemiesAttack();
            clock = 0;
        }
    }

    public int countEnemy() {
        return enemies.size();
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public void addEnemy(Enemy enemy) {
        enemy.setBattle(this);
        enemiesWaitingRoom.add(enemy);

        // Notify view
        EnemyInfo info = new EnemyInfo(enemy.getHealth(), enemy.getWord(), enemy.getType());
        subject.notifyAddEnemiesObservers(List.of(info));
    }
}
