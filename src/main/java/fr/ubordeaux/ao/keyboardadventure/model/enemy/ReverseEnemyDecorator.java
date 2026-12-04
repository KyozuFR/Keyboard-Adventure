package fr.ubordeaux.ao.keyboardadventure.model.enemy;

import fr.ubordeaux.ao.keyboardadventure.utils.EnemyType;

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
    public EnemyType getType() {
        EnemyType type = super.getType();
        if(type == EnemyType.BOSS) {
            return type;
        }
        return EnemyType.JUNGLE;
    }
}
