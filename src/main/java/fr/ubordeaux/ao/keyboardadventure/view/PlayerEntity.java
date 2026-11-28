package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.view.Orientation;
import fr.ubordeaux.ao.mazing.view.entity.AnimatedEntity;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;

public class PlayerEntity extends GameEntity {

    // Constructors :
    public PlayerEntity() {
        this(50, 10, 4, 0);
    }

    public PlayerEntity(int health, int xPosition, int yPosition, int zPosition) {
        super(AnimatedSprites.CRUSADER_IDLE, health, xPosition, yPosition, zPosition);
        setOrientation(Orientation.NORTH);
        updateWord("");
    }

    // Methods :
    public void setIdleAnimation() {
        setSprite(AnimatedSprites.CRUSADER_IDLE);
    }

    public void setAttackAnimation() {
        setSprite(AnimatedSprites.CRUSADER_ATTACK);
    }

    public void setHitAnimation() {
        setSprite(AnimatedSprites.CRUSADER_HIT);
    }
}
