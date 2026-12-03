package fr.ubordeaux.ao.keyboardadventure.view;

import fr.ubordeaux.ao.keyboardadventure.utils.DonjonType;
import fr.ubordeaux.ao.keyboardadventure.model.Observer;
import fr.ubordeaux.ao.keyboardadventure.utils.EnemyInfo;
import fr.ubordeaux.ao.mazing.Scene;
import fr.ubordeaux.ao.mazing.view.Orientation;
import fr.ubordeaux.ao.mazing.view.entity.FloorTile;
import fr.ubordeaux.ao.mazing.view.sprite.IsometricSprites;
import fr.ubordeaux.ao.mazing.view.Point;
import fr.ubordeaux.ao.mazing.view.sprite.Sprite;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class GameView extends View implements Observer {

    // Constants :
    private static final int WINDOW_WIDTH = 1500;
    private static final int WINDOW_HEIGHT = 1200;
    private static final int SCENE_SIZE = 10;
    private static final int ZOOM = 1;
    private static final boolean DEBUG = true;
    private static final String END_DONJON_LABEL = "Donjon terminé !";
    private static final String END_DONJON_BUTTON = "Retour au hub";
    private static final int OFFSET_ENEMY_X = 3;
    private static final int OFFSET_ENEMY_Y = 12;


    // Properties :
    private final Scene scene;
    private PlayerEntity player;
    private final List<EnemyEntity> enemies;
    private final BitSet enemyPositions;
    private boolean running;


    // Constructors :
    public GameView() {
        this.running = false;
        this.scene = new Scene(WINDOW_WIDTH, WINDOW_HEIGHT, SCENE_SIZE, SCENE_SIZE);
        scene.setDebug(DEBUG);
        getPanel().setLayout(null);
        paintDonjon(DonjonType.NORMAL);

        // Player :
        scene.startAnimation(24);
        scene.setZoom(ZOOM);
        scene.show();

        // Enemies :
        this.enemies = new ArrayList<>();
        this.enemyPositions = new BitSet();
    }


    // Methods :
    @Override
    public boolean isRunning() {
        return running;
    }

    /**
     * Set scene to the donjon.
     * @param type the type of the donjon to be painted.
     */
    private void paintDonjon(DonjonType type) {
        scene.clearRenderables();
        switch (type) {
            case NORMAL -> paintDecor(IsometricSprites.STONE, IsometricSprites.BARREL);
            case FIRE -> paintDecor(IsometricSprites.STONE, IsometricSprites.CHAIR);
            case SNOW -> paintDecor(IsometricSprites.STONE, IsometricSprites.CHEST_CLOSED);
            case JUNGLE -> paintDecor(IsometricSprites.DIRT, IsometricSprites.WOODEN_PILE);
            default -> throw new IllegalArgumentException("Invalid DonjonType");
        }
    }


    /**
     * Draw floor and decor on the scene.
     * @param floor floor of the scene.
     * @param object objects of the scene at static position.
     */
    private void paintDecor(Sprite floor, Sprite object) {
        for(int x = 0; x < SCENE_SIZE; x++) {
            for(int y = 0; y < SCENE_SIZE; y++) {
                scene.addRenderable(new FloorTile(floor, Orientation.NORTH, x, y, 0));
            }
        }

        List<Point> points = new ArrayList<>();
        points.add(new Point(1, 4));
        points.add(new Point(2, 5));
        points.add(new Point(4, 1));
        points.add(new Point(5, 1));
        points.add(new Point(8, 4));
        points.add(new Point(8, 5));
        points.add(new Point(9, 5));

        for(Point p : points) {
            scene.addRenderable(new FloorTile(object, Orientation.NORTH, p.x(), p.y(), 0));
        }
    }

    public JPanel getPanel() {
        return scene.getPanel();
    }

    @Override
    public void update() {
        // TODO
    }

    /**
     * Remove all enemy entities of the scene.
     */
    private void cleanEntity() {

        // Remove all renderable on the scene
        for(EnemyEntity entity : enemies) {
            scene.removeRenderable(entity);
        }

        // Remove all entity on our array
        enemies.clear();

        // Clear all positions
        enemyPositions.clear();
    }

    /**
     * Compute position of the next enemies.
     * @return the next free position of the grid.
     */
    private Point computePosition() {
        int i = enemyPositions.nextClearBit(OFFSET_ENEMY_X);
        enemyPositions.set(i);
        return new Point(i, OFFSET_ENEMY_Y);
    }

    /**
     * Add enemies on the scene.
     * @param enemyInfos information of enemies to be added.
     */
    private void addEnemies(List<EnemyInfo> enemyInfos) {

        for(EnemyInfo info : enemyInfos) {

            EnemyEntity entity;
            Point pos = computePosition();

            switch (info.getType()) {
                case NORMAL -> entity = new EnemyEntity(info.getHealth(), pos.x(), pos.y(), 0);
                case FIREBALL -> entity = new ProjectileEntity(pos.x(), pos.y(), 0);
                case FIRE -> entity = new EnemyEntity(info.getHealth(), pos.x(), pos.y(), 0, new Color(255, 0, 0, 100));
                case SNOW -> entity = new EnemyEntity(info.getHealth(), pos.x(), pos.y(), 0, new Color(0, 255, 255, 100));
                case JUNGLE -> entity = new EnemyEntity(info.getHealth(), pos.x(), pos.y(), 0, new Color(0, 255, 0, 100));

                case BOSS -> {
                    entity = new EnemyEntity(info.getHealth(), pos.x(), pos.y(), 0);
                    entity.setScale(2);
                }

                default -> throw new IllegalArgumentException("Invalid type");
            }
            entity.updateWord(info.getWord());

            scene.addRenderable(entity);
            enemies.add(entity);
            entity.moveAnimated(0, -6);
        }
    }

    @Override
    public void updateStartBattle(List<EnemyInfo> enemyInfos) {
        running = false;
        cleanEntity();
        addEnemies(enemyInfos);
        running = true;
    }

    @Override
    public void updateEnemyDeath(int index) {

        EnemyEntity entity = enemies.get(index);
        entity.setDeathAnimation();
        sleep(500);

        // We remove spider but only on the scene and position
        scene.removeRenderable(entity);
        enemyPositions.clear(entity.getX());
    }

    @Override
    public void updateEnemyHit(int index, int newHealth, String newWord) {
        EnemyEntity enemy = enemies.get(index);
        enemy.updateHealth(newHealth);
        enemy.updateWord(newWord);
    }

    @Override
    public void updateStartDonjon(DonjonType type, int playerHealth) {
        paintDonjon(type);
        this.player = new PlayerEntity(playerHealth);
        scene.addRenderable(player);
    }

    @Override
    public void updateEndDonjon() {

        // Remove old entities
        scene.removeRenderable(this.player);
        cleanEntity();

        // Display end menu
        JPanel panel = getPanel();

        // Label
        Label label = new Label(END_DONJON_LABEL, 50);
        label.setBounds((WINDOW_WIDTH - 500) / 2, 300, 500, 100);
        panel.add(label);

        // Bouton return to hub:
        JButton button = new JButton(END_DONJON_BUTTON);
        button.setBounds((WINDOW_WIDTH - 500) / 2, 450, 500, 50);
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