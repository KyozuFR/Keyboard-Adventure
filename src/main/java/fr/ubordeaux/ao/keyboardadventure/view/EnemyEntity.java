package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.view.Orientation;
import fr.ubordeaux.ao.mazing.view.Point;
import fr.ubordeaux.ao.mazing.view.entity.AnimatedEntity;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedOrientedSprite;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;

import java.awt.*;

public class EnemyEntity extends GameEntity {

    // Constants :
    private final int HEALTHBAR_Y = -100;

    // Constructors :
    public EnemyEntity(int health) {
        super(AnimatedSprites.SPIDER_WALK, health, 4, 5, 0);
    }

    public EnemyEntity(int health, int xPosition, int yPosition, int zPosition) {
        super(AnimatedSprites.SPIDER_WALK, health, xPosition, yPosition, zPosition);
    }

    // Methods :
    public int getHealthbarY() {
        return HEALTHBAR_Y;
    }

    public void setAttackAnimation() {
        setSprite(AnimatedSprites.SPIDER_ATTACK);
    }

    public void setDeathAnimation() {
        setSprite(AnimatedSprites.SPIDER_DEATH);
    }

    public void setWalkAnimation() {
        setSprite(AnimatedSprites.SPIDER_WALK);
    }
}
