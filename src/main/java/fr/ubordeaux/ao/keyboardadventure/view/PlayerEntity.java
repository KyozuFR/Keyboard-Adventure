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

    /**
     * Create the player at the default position.
     * @param health the initial and maximum health of the player.
     */
    public PlayerEntity(int health) {
        this(health, 5, 3, 0);
    }

    /**
     * Create the player.
     * @param health the initial and maximum health of the player.
     * @param xPosition the x position of the player on the scene.
     * @param yPosition the y position of the player on the scene.
     * @param zPosition the z position of the player on the scene.
     */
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

    /**
     * Display the idle animation of the player.
     */
    public void setIdleAnimation() {
        setSprite(AnimatedSprites.CRUSADER_IDLE);
    }

    /**
     * Display the attack animation of the player.
     */
    public void setAttackAnimation() {
        setSprite(AnimatedSprites.CRUSADER_ATTACK);
    }

    /**
     * Display the hit animation of the player.
     */
    public void setHitAnimation() {
        setSprite(AnimatedSprites.CRUSADER_HIT);
    }
}
