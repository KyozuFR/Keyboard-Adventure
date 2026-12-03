package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.attackStrategy.AttackStrategy;
import fr.ubordeaux.ao.keyboardadventure.model.debuff.Debuff;

public interface Entity {

    void attack(Entity entity);

    void hurt(int damage);
    
    void reset();

    int getHealth();

    boolean isAlive();

    void die();

    void addDebuff(Debuff debuff);

    void changeAttackStrategy(AttackStrategy attackStrategy);
}
