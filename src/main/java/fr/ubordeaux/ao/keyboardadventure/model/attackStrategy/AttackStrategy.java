package fr.ubordeaux.ao.keyboardadventure.model.attackStrategy;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;

public interface AttackStrategy {
    void attack(Entity entity,int damage);

    void resetStrategy();
}
