package fr.ubordeaux.ao.keyboardadventure.model;
import java.util.HashMap;
import java.util.Map;

public class Hub {
    Map<Integer, String> level = new HashMap<>();
    private String currentWord;

    public Hub() {
        level.put(1,"Normal!");
        level.put(2,"Feu De Fou");
        level.put(3,"Glace");
        level.put(4,"Crazy level");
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
        System.out.println("Current word player: " + currentWord);
        currentWord = "";
        for(Map.Entry<Integer, String> entry : level.entrySet()) {
            if(entry.getValue().equals(currentWord)) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }

    }
}