package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.view.Orientation;
import fr.ubordeaux.ao.mazing.view.entity.AnimatedEntity;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedOrientedSprite;

import java.awt.*;

/**
 * Represent an entity of our view.
 */
public class GameEntity extends AnimatedEntity {

    // Constants :
    private static final Color LABEL_FOREGROUND = Color.WHITE;
    // private static final Color LABEL_BACKGROUND = Color.WHITE;

    protected int LABEL_X = 60;
    protected int LABEL_Y = 20;

    private static final Color HEALTHBAR_FOREGROUND = Color.GREEN;
    private static final Color HEALTHBAR_BACKGROUND = Color.RED;

    protected int HEALTHBAR_X = 90;
    private static final int HEALTHBAR_W = 70;
    private static final int HEALTHBAR_H = 15;
    private static final int MOVE_NB_FRAME = 24;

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
        g.fillRect(screenX + HEALTHBAR_X, screenY + getHealthbarY(), HEALTHBAR_W, HEALTHBAR_H);
        g.setColor(HEALTHBAR_FOREGROUND);
        g.fillRect(screenX + HEALTHBAR_X, screenY + getHealthbarY(), (int)((double)HEALTHBAR_W * getHealthPart()), HEALTHBAR_H);

        // Label
        int x = screenX + LABEL_X;
        int y = screenY + LABEL_Y;
        g.setFont(new Font("Calibri", Font.BOLD, 25));
        g.setColor(LABEL_FOREGROUND);
        g.drawString(word,x,y );
    }


    /**
     * Compute the health bar y offset.
     * @return y offset
     */
    public int getHealthbarY() {
        return 0;
    }

    public void updateWord(String word) {
        this.word = word;
    }


    /**
     * Compute health proportion of the entity.
     */
    public double getHealthPart() {
        return (double)health / (double)maxHealth;
    }

    public void updateHealth(int health) {
        this.health = health;
    }

    /**
     * Move entity with an animation
     * @param deltaX
     * @param deltaY
     */
    public void moveAnimated(double deltaX, double deltaY) {
        double offsetX = deltaX / MOVE_NB_FRAME;
        double offsetY = deltaY / MOVE_NB_FRAME;

        for(int j = 0; j < MOVE_NB_FRAME; j++) {
            moveInDirection(offsetX, offsetY);
            View.sleep(50);
        }
    }
}
