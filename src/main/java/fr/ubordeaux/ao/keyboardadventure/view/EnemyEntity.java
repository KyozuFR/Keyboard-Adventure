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
    public EnemyEntity(AnimatedOrientedSprite sprite, int health, int xPosition, int yPosition, int zPosition, Color color) {
        super(sprite, health, xPosition, yPosition, zPosition);
        this.color = color;
    }

    // Methods :
    @Override
    public int getHealthbarY() {
        return HEALTHBAR_Y;
    }

    public Color getColor() {
        return color;
    }

    public abstract void setAttackAnimation();

    public abstract void setDeathAnimation();

    public abstract void setWalkAnimation();
}
