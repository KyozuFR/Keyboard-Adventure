package fr.ubordeaux.ao.keyboardadventure.model.enemy;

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
}
