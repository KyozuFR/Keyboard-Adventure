package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.util.EnemyType;

import java.util.List;

public class ReverseEnemyDecorator extends EnemyDecorator {

    // Constructors :
    ReverseEnemyDecorator(Enemy enemy){
        super(enemy);
        reverseWord();
    }

    // Methods :
    @Override
    public void generateWord() {
        super.generateWord();
        reverseWord();
    }

    private void reverseWord(){
        this.setWord(new StringBuilder(this.getWord()).reverse().toString());
    }

    @Override
    public List<EnemyType> getTypes() {
        List<EnemyType> type = super.getTypes();
        type.add(EnemyType.JUNGLE);
        return type;
    }
}
