package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.view.Orientation;
import fr.ubordeaux.ao.mazing.view.entity.AnimatedEntity;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;

import java.awt.*;

/**
 * Represents the player of our view.
 */
public class PlayerEntity extends GameEntity {

    // Constants :
    private final int HEALTHBAR_Y = -175;

    // Constructors :
    public PlayerEntity(int health) {
        this(health, 5, 3, 0);
    }

    public PlayerEntity(int health, int xPosition, int yPosition, int zPosition) {
        super(AnimatedSprites.CRUSADER_IDLE, health, xPosition, yPosition, zPosition);
        setOrientation(Orientation.NORTH);
        updateWord("");
    }

    // Methods :
    @Override
    public int getHealthbarY() {
        return HEALTHBAR_Y;
    }

    public void setIdleAnimation() {
        setSprite(AnimatedSprites.CRUSADER_IDLE);
    }

    public void setAttackAnimation() {
        setSprite(AnimatedSprites.CRUSADER_ATTACK);
    }

    public void setHitAnimation() {
        setSprite(AnimatedSprites.CRUSADER_HIT);
    }
}
