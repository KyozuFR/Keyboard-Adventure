package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.mazing.Scene;
import fr.ubordeaux.ao.mazing.view.Orientation;
import fr.ubordeaux.ao.mazing.view.entity.FloorTile;
import fr.ubordeaux.ao.mazing.view.sprite.IsometricSprites;

import javax.swing.*;
import java.util.List;

public class HubView extends View{

    // Constants :
    private static final int SCENE_SIZE = 20;

    // Properties :
    private final Scene scene;
    private PlayerEntity player;

    public HubView() {
        this.scene = new Scene(800, 600, SCENE_SIZE, SCENE_SIZE);
        floor();

        this.player = new PlayerEntity(10, 7, 0);
        scene.addRenderable(player);
        scene.startAnimation(24);
        scene.show();
        getPanel().setLayout(null);
    }

    // Methods :
    private void floor(){
        // Ajout du sol.
        for (int x = 0; x < SCENE_SIZE; x++) {
            for (int y = 0; y < SCENE_SIZE; y++) {
                scene.addRenderable(new FloorTile(
                        IsometricSprites.STONE,
                        Orientation.NORTH,
                        x, y, 0));
            }
        }
    }

    public JPanel getPanel() {
        return scene.getPanel();
    }

    @Override
    public void update() {

    }

    @Override
    public void updateStartBattle(int n, List<String> enemyLabels) {

    }

    @Override
    public void updateEnemyDeath(int index) {

    }

    @Override
    public void updateEnemyAttack(int index) {

    }

    @Override
    public void updatePlayerAttack() {

    }
}