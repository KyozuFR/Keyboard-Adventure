package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.view.Orientation;
import fr.ubordeaux.ao.mazing.view.entity.AnimatedEntity;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedOrientedSprite;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;

import java.awt.*;

public class GameEntity extends AnimatedEntity {

    // Constants :
    private static final Color LABEL_FOREGROUND = Color.WHITE;
    // private static final Color LABEL_BACKGROUND = Color.WHITE;

    private static final int LABEL_X = 15;
    private static final int LABEL_Y = 10;

    private static final Color HEALTHBAR_FOREGROUND = Color.GREEN;
    private static final Color HEALTHBAR_BACKGROUND = Color.RED;

    private static final int HEALTHBAR_X = 85;
    private static final int HEALTHBAR_Y = -100;
    private static final int HEALTHBAR_W = 70;
    private static final int HEALTHBAR_H = 15;

    // Properties :
    private String word;
    private final int maxHealth;
    private int health;


    // Constructors :
    public GameEntity(AnimatedOrientedSprite sprite, int health, int xPosition, int yPosition, int zPosition) {
        super(sprite, Orientation.SOUTH, xPosition, yPosition, zPosition);
        this.maxHealth = health;
        this.health = health;
    }

    public GameEntity(AnimatedOrientedSprite sprite, int health) {
        this(sprite, health, 4, 5, 0);
    }

    // Methods :
    @Override
    public void renderInScreen(Graphics2D g, int screenX, int screenY, int animationTick, int zoom) {
        super.renderInScreen(g, screenX, screenY, animationTick, zoom);

        // Healthbar
        g.setColor(HEALTHBAR_BACKGROUND);
        g.fillRect(screenX + HEALTHBAR_X, screenY + HEALTHBAR_Y, HEALTHBAR_W, HEALTHBAR_H);
        g.setColor(HEALTHBAR_FOREGROUND);
        g.fillRect(screenX + HEALTHBAR_X, screenY + HEALTHBAR_Y, (int)((double)HEALTHBAR_W * getHealthPart()), HEALTHBAR_H);

        // Label
        g.setFont(new Font("Calibri", Font.BOLD, 25));
        g.setColor(LABEL_FOREGROUND);
        g.drawString(word, screenX + LABEL_X, screenY + LABEL_Y);
    }

    public void updateWord(String word) {
        this.word = word;
    }

    public double getHealthPart() {
        return (double)maxHealth / (double)health;
    }

    public void updateHealth(int health) {
        this.health = health;
    }

}
