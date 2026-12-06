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

    /** The x offset of the word, in pixels. */
    protected int LABEL_X = 60;
    /** The y offset of the word, in pixels. */
    protected int LABEL_Y = 20;

    private static final Color HEALTHBAR_FOREGROUND = Color.GREEN;
    private static final Color HEALTHBAR_BACKGROUND = Color.RED;

    /** The x offset of the health bar, in pixels. */
    protected int HEALTHBAR_X = 90;
    private static final int HEALTHBAR_W = 70;
    private static final int HEALTHBAR_H = 15;
    private static final int MOVE_NB_FRAME = 24;

    // Properties :
    private String word;
    private final int maxHealth;
    private int health;


    // Constructors :

    /**
     * Create an entity.
     * @param sprite the sprite of the entity.
     * @param health the initial and maximum health of the entity.
     * @param xPosition the x position of the entity on the scene.
     * @param yPosition the y position of the entity on the scene.
     * @param zPosition the z position of the entity on the scene.
     */
    public GameEntity(AnimatedOrientedSprite sprite, int health, int xPosition, int yPosition, int zPosition) {
        super(sprite, Orientation.SOUTH, xPosition, yPosition, zPosition);
        this.maxHealth = health;
        this.health = health;
    }

    // Methods :

    /**
     * Draw the entity with its health bar and its word.
     * @param g the graphics to draw on.
     * @param screenX the x position of the entity on the screen, in pixels.
     * @param screenY the y position of the entity on the screen, in pixels.
     * @param animationTick the current tick of the animation.
     * @param zoom the zoom of the scene.
     */
    @Override
    public void renderInScreen(Graphics2D g, int screenX, int screenY, int animationTick, int zoom) {

        // Sprite display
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

    /**
     * Update the word displayed with the entity.
     * @param word the new word of the entity.
     */
    public void updateWord(String word) {
        this.word = word;
    }


    /**
     * Compute health proportion of the entity.
     * @return the health of the entity divided by its maximum health.
     */
    public double getHealthPart() {
        return (double)health / (double)maxHealth;
    }

    /**
     * Update the health displayed with the entity.
     * @param health the new health of the entity.
     */
    public void updateHealth(int health) {
        this.health = health;
    }

    /**
     * Move entity with an animation
     * @param deltaX the distance to move on the x axis.
     * @param deltaY the distance to move on the y axis.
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
