package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.EnemyType;
import fr.ubordeaux.ao.keyboardadventure.view.EnemyInfo;

import java.util.ArrayList;
import java.util.List;

public class Donjon {

    // Properties :
    private Subject subject;
    private Player player;
    private final List<Battle> battles;
    private int index;


    // Constructor
    public Donjon(Subject subject, List<Battle> battles) {
        this.subject = subject;
        this.battles = battles;
        this.index = 0;
    }

    // Methods :
    public void start(Player player) {
        this.player = player;
        this.index = 0;
    }

    public void run(Player player) {
        subject.notifyStartDonjonObservers(player.getHealth());
        start(player);
        while (!isOver()) {
            Battle battle = getCurrentBattle();

            List<EnemyInfo> enemyInfos = new ArrayList<>();
            for(Enemy enemy : battle.getEnemies()) {
                enemyInfos.add(new EnemyInfo(enemy.getHealth(), enemy.getWord(), enemy.getType()));
            }
            subject.notifyStartBattleObservers(enemyInfos);

            battle.run(player);
            nextBattle();
        }
        subject.notifyEndDonjonObservers();
    }

    public boolean isOver() {
        return !player.isAlive() || battles.size() == index;
    }

    public void nextBattle() {
        index++;
    }

    public Battle getCurrentBattle() {
        return battles.get(index);
    }

    public Player getPlayer() {
        return player;
    }
}
