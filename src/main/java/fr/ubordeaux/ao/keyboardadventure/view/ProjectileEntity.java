package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;

/**
 * Represents a projectile of our view.
 */
public class ProjectileEntity extends EnemyEntity {

    // Constructors :
    public ProjectileEntity() {
        this(4, 5, 0);
    }

    public ProjectileEntity(int xPosition, int yPosition, int zPosition) {
        super(1, xPosition, yPosition, zPosition);
        setScale(0.75);
    }

    // Methods :
    @Override
    public void setAttackAnimation() {
        setSprite(AnimatedSprites.SPIDER_DEATH);
    }
}
