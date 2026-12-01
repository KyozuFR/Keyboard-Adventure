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
    private final int COLOR_X = 50;
    private final int COLOR_Y = -80;
    private final int COLOR_W = 150;
    private final int COLOR_H = 80;


    // Properties :
    private Color color;

    // Constructors :
    public EnemyEntity(int health, int xPosition, int yPosition, int zPosition, Color color) {
        super(AnimatedSprites.SPIDER_WALK, health, xPosition, yPosition, zPosition);
        this.color = color;
    }

    public EnemyEntity(int health, int xPosition, int yPosition, int zPosition) {
        this(health, xPosition, yPosition, zPosition, new Color(0, 0, 0, 0));
    }

    public EnemyEntity(int health) {
        this(health, 4, 5, 0);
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

    @Override
    public void renderInScreen(Graphics2D g, int screenX, int screenY, int animationTick, int zoom) {
        super.renderInScreen(g, screenX, screenY, animationTick, zoom);

        if(color.getAlpha() <= 0) {
            return;git st
        }
        g.setColor(color);
        g.fillRect(screenX + COLOR_X, screenY + COLOR_Y, COLOR_W, COLOR_H);
    }
}
