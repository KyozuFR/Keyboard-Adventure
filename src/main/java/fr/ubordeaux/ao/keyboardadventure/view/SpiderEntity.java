package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;

import java.awt.*;

/**
 * Represent a spider enemy of our view.
 */
public class SpiderEntity extends EnemyEntity {

    // Constants :
    private final int COLOR_X = 50;
    private final int COLOR_Y = -80;
    private final int COLOR_W = 150;
    private final int COLOR_H = 80;


    // Constructors :

    /**
     * Create a spider with a color.
     * @param health the initial and maximum health of the spider.
     * @param xPosition the x position of the spider on the scene.
     * @param yPosition the y position of the spider on the scene.
     * @param zPosition the z position of the spider on the scene.
     * @param color the color drawn over the spider.
     */
    public SpiderEntity(int health, int xPosition, int yPosition, int zPosition, Color color) {
        super(AnimatedSprites.SPIDER_WALK, health, xPosition, yPosition, zPosition, color);
    }

    /**
     * Create a spider without color.
     * @param health the initial and maximum health of the spider.
     * @param xPosition the x position of the spider on the scene.
     * @param yPosition the y position of the spider on the scene.
     * @param zPosition the z position of the spider on the scene.
     */
    public SpiderEntity(int health, int xPosition, int yPosition, int zPosition) {
        this(health, xPosition, yPosition, zPosition, new Color(0, 0, 0, 0));
    }

    // Methods :
    @Override
    public void setAttackAnimation() {
        setSprite(AnimatedSprites.SPIDER_ATTACK);
    }

    @Override
    public void setDeathAnimation() {
        setSprite(AnimatedSprites.SPIDER_DEATH);
    }

    @Override
    public void setWalkAnimation() {
        setSprite(AnimatedSprites.SPIDER_WALK);
    }

    /**
     * Draw the spider with its color over it, unless this color is transparent.
     * @param g the graphics to draw on.
     * @param screenX the x position of the spider on the screen, in pixels.
     * @param screenY the y position of the spider on the screen, in pixels.
     * @param animationTick the current tick of the animation.
     * @param zoom the zoom of the scene.
     */
    @Override
    public void renderInScreen(Graphics2D g, int screenX, int screenY, int animationTick, int zoom) {
        super.renderInScreen(g, screenX, screenY, animationTick, zoom);

        Color color = getColor();
        if(color.getAlpha() <= 0) {
            return;
        }
        g.setColor(color);
        g.fillRect(screenX + COLOR_X, screenY + COLOR_Y, COLOR_W, COLOR_H);
    }
}
