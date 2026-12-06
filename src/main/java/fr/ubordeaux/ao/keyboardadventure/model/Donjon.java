package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyInfo;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a donjon of the game. It is a sequence of battle.
 */
public class Donjon {

    // Properties :
    private Subject subject;
    private Player player;
    private final List<Battle> battles;
    private int index;


    // Constructor

    /**
     * Create a donjon.
     * @param subject the subject which notifies the observers of the donjon.
     * @param battles the battles of the donjon, in the order they are fought.
     */
    public Donjon(Subject subject, List<Battle> battles) {
        this.subject = subject;
        this.battles = battles;
        this.index = 0;
    }

    // Methods :

    /**
     * Prepare donjon to be run. Must be call before each run.
     * @param player the player of the donjon
     */
    public void start(Player player) {
        this.player = player;
        this.index = 0;
    }

    /**
     * Run the donjon
     * @param player the player of the donjon
     */
    public void run(Player player) {
        start(player);
        while (!isOver()) {
            Battle battle = getCurrentBattle();

            List<EnemyInfo> enemyInfos = new ArrayList<>();
            for(Enemy enemy : battle.getEnemies()) {
                enemyInfos.add(new EnemyInfo(enemy.getHealth(), enemy.getWord(), enemy.getTypes()));
            }

            subject.notifyStartBattleObservers(enemyInfos);
            battle.run(player);
            nextBattle();
        }
        subject.notifyEndDonjonObservers();
    }

    /**
     * Compute if donjon is over
     * @return true if donjon is over
     */
    public boolean isOver() {
        return !player.isAlive() || battles.size() == index;
    }

    /**
     * Prepare next battle of the donjon.
     */
    private void nextBattle() {
        index++;
    }

    /**
     * Get the current battle of the donjon.
     * @return the current battle
     */
    public Battle getCurrentBattle() {
        return battles.get(index);
    }
}
