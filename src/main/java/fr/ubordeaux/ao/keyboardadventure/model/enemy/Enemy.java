package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.model.Battle;
import fr.ubordeaux.ao.keyboardadventure.model.Entity;
import fr.ubordeaux.ao.keyboardadventure.utils.EnemyType;

public interface Enemy extends Entity {

    void generateWord();

    String getWord();

    Battle getBattle();

    void setBattle(Battle battle);

    EnemyType getType();
}
