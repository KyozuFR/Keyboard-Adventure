package fr.ubordeaux.ao.keyboardadventure.model;

import java.util.List;

public interface Observer {
    void update();

    void updateStartBattle(List<String> enemyLabels);

    void updateEndDonjon();

    void updateEnemyDeath(int index);

    void updateEnemyAttack(int index, int newHealth);

    void updateEnemyHit(int index, int newHealth, String newWord);

    void updatePlayerAttack();

    void updateWord(String word);
}
