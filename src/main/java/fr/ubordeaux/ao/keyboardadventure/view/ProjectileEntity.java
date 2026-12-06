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

    /**
     * Create a projectile at the default position.
     */
    public ProjectileEntity() {
        this(4, 5, 0);
    }

    /**
     * Create a projectile.
     * @param xPosition the x position of the projectile on the scene.
     * @param yPosition the y position of the projectile on the scene.
     * @param zPosition the z position of the projectile on the scene.
     */
    public ProjectileEntity(int xPosition, int yPosition, int zPosition) {
        super(AnimatedSprites.SPIDER_WALK, 1, xPosition, yPosition, zPosition, Color.RED);
        setScale(0.75);
    }

    // Methods :

    /**
     * Do nothing: a projectile has no attack animation.
     */
    @Override
    public void setAttackAnimation() {
    }

    /**
     * Do nothing: a projectile has no death animation.
     */
    @Override
    public void setDeathAnimation() {
    }

    /**
     * Do nothing: a projectile has no walk animation.
     */
    @Override
    public void setWalkAnimation() {
    }

    /**
     * Draw the projectile with a red circle over it.
     * @param g the graphics to draw on.
     * @param screenX the x position of the projectile on the screen, in pixels.
     * @param screenY the y position of the projectile on the screen, in pixels.
     * @param animationTick the current tick of the animation.
     * @param zoom the zoom of the scene.
     */
    @Override
    public void renderInScreen(Graphics2D g, int screenX, int screenY, int animationTick, int zoom) {

        super.renderInScreen(g, screenX, screenY, animationTick, zoom);

        g.setColor(Color.RED);
        g.fillOval(screenX + CIRCLE_OFFSET_X, screenY + CIRCLE_OFFSET_Y, CIRCLE_SIZE, CIRCLE_SIZE);
    }
}
