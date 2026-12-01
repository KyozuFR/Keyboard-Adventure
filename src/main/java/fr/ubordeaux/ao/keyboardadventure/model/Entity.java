package fr.ubordeaux.ao.keyboardadventure.model;

import fr.ubordeaux.ao.keyboardadventure.model.debuff.Debuff;

public interface Entity {

    void attack(Entity entity);

    void hurt(int damage);

    void freeze();

    void reset();

    int getHealth();

    boolean isAlive();

    void die();

    void addDebuff(Debuff debuff);
}
