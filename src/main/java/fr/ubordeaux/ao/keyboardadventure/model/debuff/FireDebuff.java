package fr.ubordeaux.ao.keyboardadventure.model.debuff;

import fr.ubordeaux.ao.keyboardadventure.model.Entity;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Represents a burn, which hurts an entity some time after the attack.
 */
public class FireDebuff implements Debuff{

    // Constants :
    private static final int NB_EFFECT = 3;
    private static final int DAMAGE = 1;
    //ms
    private static final int DELAY = 1000;

    /**
     * Make an entity burn: after a delay, it takes damage several times.
     * @param entity the entity which burns.
     */
    @Override
    public void applyEffect(Entity entity){
        for(int i = NB_EFFECT; i>0; i--){
            Timer timer = new Timer("fireDebuff Timer");
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    try {
                        entity.hurt(DAMAGE);
                    } finally {
                        timer.cancel();
                    }
                }
            }, DELAY);
        }
    }
}
