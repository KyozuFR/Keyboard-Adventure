package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.enemy.ConcreteEnemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.EnemyBuilder;
import fr.ubordeaux.ao.keyboardadventure.view.EnemyInfo;

import java.util.ArrayList;
import java.util.List;

public class Model implements Subject {

    // Properties:
    private Donjon donjon;
    private Player player;
    private static List<Observer> observers;

    // Constructors :
    public Model() {
        Model.observers = new ArrayList<>();
    }

    // Methods :
    public void debugDonjon() {
        player = new Player(100,1);
        List<Enemy> enemies = new ArrayList<>();

        EnemyBuilder builder = EnemyBuilder.baseEnemy();
        enemies.add(builder.build());
        builder = EnemyBuilder.baseEnemy().fireEnemy();
        enemies.add(builder.build());

        List<Battle> battles = new ArrayList<>();
        battles.add(new Battle(enemies));

        enemies = new ArrayList<>();
        builder = EnemyBuilder.baseEnemy().fireEnemy();
        enemies.add(builder.build());
        battles.add(new Battle(enemies));

        Donjon donjon = new Donjon(battles);

        startDonjon(player, donjon);
    }

    public void startDonjon(Player player, Donjon donjon) {
        this.donjon = donjon;
        donjon.run(player);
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

    public static void notifyStartBattleObservers(List<EnemyInfo> enemyInfos) {
        for(Observer o : observers) {
            o.updateStartBattle(enemyInfos);
        }
    }

    public static void notifyStartDonjonObservers(int playerHealth) {
        for(Observer o : observers) {
            o.updateStartDonjon(playerHealth);
        }
    }

    public static void notifyEndDonjonObservers() {
        for(Observer o : observers) {
            o.updateEndDonjon();
        }
    }

    public static void notifyEnemyAttackObservers(int index, int newHealth) {
        for(Observer o : observers) {
            o.updateEnemyAttack(index, newHealth);
        }
    }

    public static void notifyEnemyDeathObservers(int index) {
        for(Observer o : observers) {
            o.updateEnemyDeath(index);
        }
    }

    public static void notifyEnemyHitObservers(int i, int newHealth, String newWord) {
        for(Observer o : observers) {
            o.updateEnemyHit(i, newHealth, newWord);
        }
    }

    public void notifyWordObservers() {
        for(Observer o : observers) {
            o.updateWord(player.getCurrentWord());
        }
    }

    public static void notifyPlayerAttackObservers() {
        for(Observer o : observers) {
            o.updatePlayerAttack();
        }
    }

    public static void notifyAddEnemiesObservers(List<EnemyInfo> enemyInfos) {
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
