package fr.ubordeaux.ao.keyboardadventure.model;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.Enemy;
import fr.ubordeaux.ao.keyboardadventure.model.enemy.EnemyBuilder;
import fr.ubordeaux.ao.keyboardadventure.view.GameView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Hub {
    Map<Integer, String> level = new HashMap<>();
    private String currentWord = "";
    private int currentLevel;
    private Model model;

    public Hub(Model model) {
        this.model = model;
        level.put(1,"normal!");
        level.put(2,"feu de fou");
        level.put(3,"glace");
        level.put(4,"crazy level");
    }

    public void writeChar(char c) {
        currentWord += c;
    }

    public void eraseChar() {
        if(currentWord == null || currentWord.isEmpty()) {
            return;
        }
        currentWord = currentWord.substring(0, currentWord.length()-1);
    }
    public void submitWord() {
        String result = currentWord;
        System.out.println("Current word hub: " + currentWord);
        currentWord = "";
        for(Map.Entry<Integer, String> entry : level.entrySet()) {
            if(entry.getValue().equals(result)) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
                currentLevel = entry.getKey();
                levelLogic(entry.getKey());
            }
        }

    }

    public void levelLogic(int levelnb){
        if (levelnb == 1) {
            Thread thread = new Thread(() -> createDonjon(2));
            thread.start();
        }
    }


    public void createDonjon(int nbenemies) {
        GameView view = new GameView();
        Player player = new Player(50);
        List<Enemy> enemies = new ArrayList<>();

        EnemyBuilder builder = EnemyBuilder.baseEnemy();
        enemies.add(builder.build());
        for(int i = 0; i < nbenemies; i++){
            builder = EnemyBuilder.baseEnemy();
            enemies.add(builder.build());
        }

        List<Battle> battles = new ArrayList<>();
        battles.add(new Battle(player, enemies));
        Donjon donjon = new Donjon(battles);

        model.startDonjon(player, donjon);
    }
}