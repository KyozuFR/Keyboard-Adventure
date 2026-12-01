package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.keyboardadventure.model.Observer;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.EnemyType;
import fr.ubordeaux.ao.mazing.Scene;
import fr.ubordeaux.ao.mazing.view.Orientation;
import fr.ubordeaux.ao.mazing.view.Point;
import fr.ubordeaux.ao.mazing.view.entity.AnimatedEntity;
import fr.ubordeaux.ao.mazing.view.entity.FloorTile;
import fr.ubordeaux.ao.mazing.view.renderer.IsometricRenderer;
import fr.ubordeaux.ao.mazing.view.sprite.AnimatedSprites;
import fr.ubordeaux.ao.mazing.view.sprite.IsometricSprites;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class GameView extends View implements Observer {

    // Constants :
    private static final int WINDOW_WIDTH = 1500;
    private static final int WINDOW_HEIGHT = 1200;
    private static final int SCENE_SIZE = 10;
    private static final int ZOOM = 1;
    private static final boolean DEBUG = true;
    private static JFrame window;
    private static final String END_DONJON_LABEL = "Donjon terminé !";
    private static final String END_DONJON_BUTTON = "Retour au hub";


    // Properties :
    private final Scene scene;
    private PlayerEntity player;
    private final List<EnemyEntity> enemies;


    // Constructors :
    public GameView() {
        this.scene = new Scene(WINDOW_WIDTH, WINDOW_HEIGHT, SCENE_SIZE, SCENE_SIZE);
        scene.setDebug(DEBUG);
        getPanel().setLayout(null);
        floor();

        // Player :
        scene.startAnimation(24);
        scene.setZoom(ZOOM);
        scene.show();

        // Enemies :
        this.enemies = new ArrayList<>();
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
        // TODO
    }

    private void cleanEntity() {
        for(EnemyEntity entity : enemies) {
            scene.removeRenderable(entity);
        }
        enemies.clear();
    }

    private void addEnemies(List<EnemyInfo> enemyInfos) {

        for(EnemyInfo info : enemyInfos) {

            EnemyEntity entity;
            switch (info.getType()) {
                case FIREBALL -> entity = new ProjectileEntity(4 + enemies.size(), 12, 0);
                case FIRE -> entity = new EnemyEntity(info.getHealth(), 4 + enemies.size(), 12, 0, new Color(255, 0, 0, 100));
                default -> entity = new EnemyEntity(info.getHealth(), 4 + enemies.size(), 12, 0);
            }
            entity.updateWord(info.getWord());

            scene.addRenderable(entity);
            enemies.add(entity);

            entity.moveAnimated(0, -6);
        }
    }

    @Override
    public void updateStartBattle(List<EnemyInfo> enemyInfos) {
        cleanEntity();
        addEnemies(enemyInfos);
    }

    @Override
    public void updateEnemyDeath(int index) {

        EnemyEntity entity = enemies.get(index);
        entity.setDeathAnimation();
        sleep(500);

        // We remove spider but only on the scene
        scene.removeRenderable(entity);
    }

    @Override
    public void updateEnemyHit(int index, int newHealth, String newWord) {
        EnemyEntity enemy = enemies.get(index);
        enemy.updateHealth(newHealth);
        enemy.updateWord(newWord);
    }

    @Override
    public void updateStartDonjon(int playerHealth) {
        this.player = new PlayerEntity(playerHealth);
        scene.addRenderable(player);
    }

    @Override
    public void updateEndDonjon() {

        // Remove old entities
        scene.removeRenderable(this.player);
        cleanEntity();

        // Display end menu :
        JPanel panel = getPanel();
        // Label
        Label label = new Label(END_DONJON_LABEL, 50);
        label.setBounds((WINDOW_WIDTH - 500) / 2, 200, 500, 100);
        panel.add(label);

        // Bouton return to hub:
        JButton button = new JButton(END_DONJON_BUTTON);
        button.setBounds((WINDOW_WIDTH - 500) / 2, 350, 500, 50);
        panel.add(button);
    }

    @Override
    public void updateEnemyAttack(int index, int newHealth) {
        EnemyEntity entity = enemies.get(index);
        entity.setAttackAnimation();
        player.setHitAnimation();
        player.updateHealth(newHealth);

        sleep(500);

        player.setIdleAnimation();

        // Remove entity if it is a fireball
        if(entity instanceof ProjectileEntity) {
            scene.removeRenderable(entity);
            return;
        }
        entity.setWalkAnimation();
    }

    @Override
    public void updatePlayerAttack() {
        player.setAttackAnimation();
        sleep(500);
        player.setIdleAnimation();
    }

    @Override
    public void updateWord(String word) {
        player.updateWord(word);
    }

    @Override
    public void updateAddEnemies(List<EnemyInfo> infos) {
        addEnemies(infos);
    }
}