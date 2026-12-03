package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.EnemyBuilder;
import fr.ubordeaux.ao.keyboardadventure.utils.EnemyInfo;

import java.util.ArrayList;
import java.util.List;

public class Model implements Subject {

    // Properties:
    private Donjon donjon;
    private final Player player;
    private final List<Observer> observers;

    // Constructors :
    public Model() {
        this.observers = new ArrayList<>();
        this.player = new Player(15, 1);
    }

    // Methods :
    private Donjon makeNormalDonjon() {

        List<Battle> battles = new ArrayList<>();

        // First battle : 2 enemies
        List<Enemy> enemies = new ArrayList<>();
        for(int i = 0; i < 2; i++) {
            EnemyBuilder builder = EnemyBuilder.baseEnemy();
            enemies.add(builder.build());
        }
        battles.add(new Battle(this, enemies));

        // Second battle : 4 enemies
        enemies = new ArrayList<>();
        for(int i = 0; i < 4; i++) {
            EnemyBuilder builder = EnemyBuilder.baseEnemy();
            enemies.add(builder.build());
        }
        battles.add(new Battle(this, enemies));

        // Final battle : 1 boss
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().build());
        battles.add(new Battle(this, enemies));

        return new Donjon(this, battles);
    }

    private Donjon makeFireDonjon() {

        List<Battle> battles = new ArrayList<>();

        // First battle : 1 enemy normal and 1 fire enemy
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().fireEnemy().build());
        battles.add(new Battle(this, enemies));

        // Second battle : 3 enemies + 1 normal enemy
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().fireEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().fireEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().fireEnemy().build());
        battles.add(new Battle(this, enemies));

        // Final battle : 1 fire boss
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().fireEnemy().build());
        battles.add(new Battle(this, enemies));

        return new Donjon(this, battles);
    }

    public void startDonjon(DonjonType type) {
        Donjon donjonToStart;
        switch (type) {
            case NORMAL -> donjonToStart = makeNormalDonjon();
            case FIRE -> donjonToStart = makeFireDonjon();
            case SNOW -> donjonToStart = makeNormalDonjon();
            case JUNGLE -> donjonToStart = makeNormalDonjon();
            default -> throw new IllegalArgumentException("Invalid DonjonType type");
        }
        startDonjon(donjonToStart);
    }

    public void startDonjon(Donjon donjon) {
        this.donjon = donjon;
        donjon.run(this.player);
    }

    public void submitWord() {
        if(!donjon.isOver()) {
            donjon.getCurrentBattle().playerSubmit();
            notifyWordObservers();
        }
    }

    public void typeChar(char c) {
        if(!donjon.isOver()) {
            player.writeChar(c);
            notifyWordObservers();
        }
    }

    public void eraseChar() {
        player.eraseChar();
        notifyWordObservers();
    }

    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyStartBattleObservers(List<EnemyInfo> enemyInfos) {
        for(Observer o : observers) {
            o.updateStartBattle(enemyInfos);
        }
    }

    @Override
    public void notifyStartDonjonObservers(int playerHealth) {
        for(Observer o : observers) {
            o.updateStartDonjon(playerHealth);
        }
    }

    @Override
    public void notifyEndDonjonObservers() {
        for(Observer o : observers) {
            o.updateEndDonjon();
        }
    }

    @Override
    public void notifyEnemyAttackObservers(int index, int newHealth) {
        for(Observer o : observers) {
            o.updateEnemyAttack(index, newHealth);
        }
    }

    @Override
    public void notifyEnemyDeathObservers(int index) {
        for(Observer o : observers) {
            o.updateEnemyDeath(index);
        }
    }

    @Override
    public void notifyEnemyHitObservers(int i, int newHealth, String newWord) {
        for(Observer o : observers) {
            o.updateEnemyHit(i, newHealth, newWord);
        }
    }

    @Override
    public void notifyWordObservers() {
        for(Observer o : observers) {
            o.updateWord(player.getCurrentWord());
        }
    }

    @Override
    public void notifyPlayerAttackObservers() {
        for(Observer o : observers) {
            o.updatePlayerAttack();
        }
    }

    @Override
    public void notifyAddEnemiesObservers(List<EnemyInfo> enemyInfos) {
        for(Observer o : observers) {
            o.updateAddEnemies(enemyInfos);
        }
    }

    @Override
    public void notifyObservers() {
        for(Observer o : observers) {
            o.update();
        }
    }
}
