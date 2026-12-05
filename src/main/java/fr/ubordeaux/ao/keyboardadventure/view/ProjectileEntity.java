package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.view.sprite.AnimatedOrientedSprite;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;

import java.awt.*;

/**
 * Represents a projectile of our view.
 */
public class ProjectileEntity extends EnemyEntity {

    // Constants :
    private final int CIRCLE_OFFSET_X = 80;
    private final int CIRCLE_OFFSET_Y = -80;
    private final int CIRCLE_SIZE = 80;

    // Constructors :
    public ProjectileEntity() {
        this(4, 5, 0);
    }

    public ProjectileEntity(int xPosition, int yPosition, int zPosition) {
        super(AnimatedSprites.SPIDER_WALK, 1, xPosition, yPosition, zPosition, Color.RED);
        setScale(0.75);
    }

    // Methods :
    @Override
    public void setAttackAnimation() {
    }

    @Override
    public void setDeathAnimation() {
    }

    @Override
    public void setWalkAnimation() {
    }

    @Override
    public void renderInScreen(Graphics2D g, int screenX, int screenY, int animationTick, int zoom) {

        super.renderInScreen(g, screenX, screenY, animationTick, zoom);

        g.setColor(Color.RED);
        g.fillOval(screenX + CIRCLE_OFFSET_X, screenY + CIRCLE_OFFSET_Y, CIRCLE_SIZE, CIRCLE_SIZE);
    }
}
