package fr.ubordeaux.ao.keyboardadventure.model.enemy;

public class ReverseEnemyDecorator extends EnemyDecorator {

    // Constructors :
    ReverseEnemyDecorator(Enemy enemy){
        super(enemy);
    }

    // Methods :
    @Override
    public String getWord() {
        return new StringBuilder(super.getWord()).reverse().toString();
    }
}
