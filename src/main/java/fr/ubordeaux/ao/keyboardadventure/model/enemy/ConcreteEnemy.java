package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import fr.ubordeaux.ao.keyboardadventure.model.Battle;
import fr.ubordeaux.ao.keyboardadventure.model.EntityConcrete;
import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

public class ConcreteEnemy extends EntityConcrete implements Enemy {

    // Properties :
    private String word;
    private Battle battle;
    private EnemyType type;
    private static List<String> lignes = null;

    // Constructors :
    public ConcreteEnemy(){
        super(2, 1);
        this.type = EnemyType.NORMAL;
        generateWord();

    }

    public ConcreteEnemy(int HP,int damage, EnemyType type) {
        super(HP, damage);
        this.type = type;
        generateWord();
    }

    // Methods :
    //get random word from JSON
    @Override
    public void generateWord() {
        if(lignes == null){
            try{lignes = Files.readAllLines(Path.of("lib/dictionary.txt"), StandardCharsets.UTF_8);
            }catch(IOException e){
                throw new UncheckedIOException(e);
            }
        }
        String tmp = lignes.get((int)(Math.random()*(lignes.size())));
        while(tmp.length()>10){
            tmp = lignes.get((int)(Math.random()*(lignes.size())));
        }
        this.word = tmp.toLowerCase();
    }
    @Override
    public String getWord() {
        return this.word;
    }

    @Override
    public void setWord(String newWord){
        this.word = newWord;
    }

    @Override
    public void setBattle(Battle battle){
        this.battle = battle;
    }

    @Override
    public Battle getBattle(){
        return this.battle;
    }

    @Override
    public List<EnemyType> getTypes() {
        List<EnemyType> types = new ArrayList<>();
        types.add(type);
        return types;
    }
}