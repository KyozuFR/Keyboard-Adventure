package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.view.sprite.AnimatedOrientedSprite;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;
import fr.ubordeaux.ao.mazing.view.sprite.Sprite;

import java.awt.*;

/**
 * Represent an enemy of our view.
 */
public abstract class EnemyEntity extends GameEntity {

    // Constants :
    private final int HEALTHBAR_Y = -100;

    // Properties :
    private Color color;

    // Constructors :

    /**
     * Create an enemy.
     * @param sprite the sprite of the enemy.
     * @param health the initial and maximum health of the enemy.
     * @param xPosition the x position of the enemy on the scene.
     * @param yPosition the y position of the enemy on the scene.
     * @param zPosition the z position of the enemy on the scene.
     * @param color the color of the enemy.
     */
    public EnemyEntity(AnimatedOrientedSprite sprite, int health, int xPosition, int yPosition, int zPosition, Color color) {
        super(sprite, health, xPosition, yPosition, zPosition);
        this.color = color;
    }

    // Methods :
    @Override
    public int getHealthbarY() {
        return HEALTHBAR_Y;
    }

    /**
     * Get the color of the enemy.
     * @return the color of the enemy.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Display the attack animation of the enemy.
     */
    public abstract void setAttackAnimation();

    /**
     * Display the death animation of the enemy.
     */
    public abstract void setDeathAnimation();

    /**
     * Display the walk animation of the enemy.
     */
    public abstract void setWalkAnimation();
}
