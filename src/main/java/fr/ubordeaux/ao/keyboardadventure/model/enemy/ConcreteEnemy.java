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

/**
 * Represents an enemy without any special capability. Decorators can add some.
 */
public class ConcreteEnemy extends EntityConcrete implements Enemy {

    // Properties :
    private String word;
    private Battle battle;
    private EnemyType type;
    private static List<String> lignes = null;

    // Constructors :

    /**
     * Create a normal enemy with the default health and damage.
     */
    public ConcreteEnemy(){
        super(2, 1);
        this.type = EnemyType.NORMAL;
        generateWord();

    }

    /**
     * Create an enemy.
     * @param HP the initial and maximum health of the enemy.
     * @param damage the damage of the attacks of the enemy.
     * @param type the type of the enemy.
     */
    public ConcreteEnemy(int HP,int damage, EnemyType type) {
        super(HP, damage);
        this.type = type;
        generateWord();
    }

    // Methods :

    /**
     * Set another word for the enemy, chosen randomly in the dictionary file. The word is in lower
     * case and has at most 10 characters.
     * @throws UncheckedIOException if the dictionary file cannot be read.
     */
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

    /**
     * Get the type of the enemy, in a new list that decorators can complete.
     * @return a list which only contains the type of the enemy.
     */
    @Override
    public List<EnemyType> getTypes() {
        List<EnemyType> types = new ArrayList<>();
        types.add(type);
        return types;
    }
}