package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.utils.EnemyInfo;

import java.util.List;

public interface Observer {
    void update();

    void updateStartBattle(List<EnemyInfo> enemyInfos);

    void updateStartDonjon(int playerHealth);

    void updateEndDonjon();

    void updateEnemyDeath(int index);

    void updateEnemyAttack(int index, int newHealth);

    void updateEnemyHit(int index, int newHealth, String newWord);

    void updatePlayerAttack();

    void updateWord(String word);

    void updateAddEnemies(List<EnemyInfo> infos);
}
