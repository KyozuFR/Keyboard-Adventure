package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.EnemyBuilder;
import fr.ubordeaux.ao.keyboardadventure.util.DonjonType;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyInfo;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the model of our MVC structure.
 */
public class Model implements Subject {

    // Properties:
    private Donjon donjon;
    private final Player player;
    private final List<Observer> observers;
    private volatile ModelState state;

    // Constructors :

    /**
     * Create a model with a new player and without observers.
     */
    public Model() {
        this.observers = new ArrayList<>();
        this.player = new Player(15, 1);
    }

    // Methods :

    /**
     * Create the normal donjon: two battles with normal enemies, then a boss.
     * @return the donjon created.
     */
    private Donjon makeNormalDonjon() {

        List<Battle> battles = new ArrayList<>();

        // First battle : 2 enemies
        List<Enemy> enemies = new ArrayList<>();
        for(int i = 0; i < 2; i++) {
            EnemyBuilder builder = EnemyBuilder.baseEnemy();
            enemies.add(builder.build());
        }
        battles.add(new Battle(this, enemies));

        // Second battle : 3 enemies
        enemies = new ArrayList<>();
        for(int i = 0; i < 3; i++) {
            EnemyBuilder builder = EnemyBuilder.baseEnemy();
            enemies.add(builder.build());
        }
        battles.add(new Battle(this, enemies));

        // Final battle : 1 boss
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.bossEnemy().build());
        battles.add(new Battle(this, enemies));

        return new Donjon(this, battles);
    }

    /**
     * Create the fire donjon: two battles with fire enemies, then a fire boss.
     * @return the donjon created.
     */
    private Donjon makeFireDonjon() {

        List<Battle> battles = new ArrayList<>();

        // First battle : 1 enemy normal and 1 fire enemy
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().fireEnemy().build());
        battles.add(new Battle(this, enemies));

        // Second battle : 2 fire enemies + 1 normal enemy
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().fireEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().fireEnemy().build());
        battles.add(new Battle(this, enemies));

        // Final battle : 1 fire boss
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.bossEnemy().fireEnemy().build());
        battles.add(new Battle(this, enemies));

        return new Donjon(this, battles);
    }

    /**
     * Create the snow donjon: two battles with ice enemies, then an ice boss.
     * @return the donjon created.
     */
    private Donjon makeSnowDonjon() {

        List<Battle> battles = new ArrayList<>();

        // First battle : 1 enemy normal and 1 ice enemy
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().iceEnemy().build());
        battles.add(new Battle(this, enemies));

        // Second battle : 1 fire + snow enemy + 1 snow enemies + 1 normal enemy
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().fireEnemy().iceEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().iceEnemy().build());
        battles.add(new Battle(this, enemies));

        // Final battle : 1 ice boss
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.bossEnemy().iceEnemy().build());
        battles.add(new Battle(this, enemies));

        return new Donjon(this, battles);
    }

    /**
     * Create the jungle donjon: two battles with jungle enemies, then a jungle boss.
     * @return the donjon created.
     */
    private Donjon makeJungleDonjon() {

        List<Battle> battles = new ArrayList<>();

        // First battle : 1 ici enemy and 1 jungle enemy
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().iceEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().reverseEnemy().build());
        battles.add(new Battle(this, enemies));

        // Second battle : 1 jungle fire enemy + 1 jungle enemy + 1 normal enemy
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.baseEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().reverseEnemy().fireEnemy().build());
        enemies.add(EnemyBuilder.baseEnemy().reverseEnemy().build());
        battles.add(new Battle(this, enemies));

        // Final battle : 1 jungle boss
        enemies = new ArrayList<>();
        enemies.add(EnemyBuilder.bossEnemy().reverseEnemy().build());
        battles.add(new Battle(this, enemies));

        return new Donjon(this, battles);
    }

    /**
     * Start the hub: reset the player and notify the observers with the names of the levels.
     */
    public void startHub() {
        player.reset();
        state = new HubState(this, player);

        List<String> levelNames = new ArrayList<>();
        for (DonjonType type : DonjonType.values()) {
            levelNames.add(type.getLevel());
        }
        notifyStartHubObservers(levelNames, player.getHealth());
    }

    /**
     * Start a donjon
     * @param type The type of the donjon to be start
     */
    public void startDonjon(DonjonType type) {

        switch (type) {
            case NORMAL -> donjon = makeNormalDonjon();
            case FIRE -> donjon = makeFireDonjon();
            case SNOW -> donjon = makeSnowDonjon();
            case JUNGLE -> donjon = makeJungleDonjon();
            default -> throw new IllegalArgumentException("Invalid DonjonType type");
        }

        notifyStartDonjonObservers(type, player.getHealth());
        state = new DonjonState(donjon, player);
        donjon.run(player);
        state = new EndDonjonState(this);
    }

    /**
     * Make player of the donjon submit word.
     */
    public void submitWord() {
        state.submitWord();
        notifyWordObservers();
    }

    /**
     * Make player type a character.
     * @param ch the character typed.
     */
    public void typeChar(char ch) {
        state.typeChar(ch);
        notifyWordObservers();
    }

    /**
     * Make player erase the last character.
     */
    public void eraseChar() {
        state.eraseChar();
        notifyWordObservers();
    }

    /**
     * Start a donjon in a new thread, so that the current thread is not blocked.
     * @param type the type of the donjon to be started.
     */
    public void launchDonjon(DonjonType type) {
        new Thread(() -> startDonjon(type)).start();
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
    public void notifyStartDonjonObservers(DonjonType type, int playerHealth) {
        for(Observer o : observers) {
            o.updateStartDonjon(type, playerHealth);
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
    public void notifyEnemyHitObservers(int index, int newHealth, String newWord) {
        for(Observer o : observers) {
            o.updateEnemyHit(index, newHealth, newWord);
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

    @Override
    public void notifyStartHubObservers(List<String> level, int playerHealth) {
        for(Observer o : observers) {
            o.updateStartHub(level, playerHealth);
        }
    }
}
