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
    public SpiderEntity(int health, int xPosition, int yPosition, int zPosition, Color color) {
        super(AnimatedSprites.SPIDER_WALK, health, xPosition, yPosition, zPosition, color);
    }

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
