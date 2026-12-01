package fr.ubordeaux.ao.keyboardadventure.model;

public class Hub {
    private int level;
    private String currentWord;

    public void writeChar(char c) {
        currentWord += c;
    }

    public void eraseChar() {
        if(currentWord == null || currentWord.isEmpty()) {
            return;
        }
        currentWord = currentWord.substring(0, currentWord.length()-1);
    }
    public String submitWord() {
        String result = currentWord;
        System.out.println("Current word player: " + currentWord);
        currentWord = "";
        return result;
    }
}