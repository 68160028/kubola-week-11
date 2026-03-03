public class ThreeDice {


    private Dice dice1;
    private Dice dice2;
    private Dice dice3;

    public ThreeDice() {

        dice1 = new Dice();
        dice2 = new Dice();
        dice3 = new Dice();

    }

    public void play() {

        rollDices();
        showDicesScore();
        showGameResult();

    }

    private void rollDices(){

        dice1.roll();
        dice2.roll();
        dice3.roll();

    }

    private void showDicesScore() {

        System.out.println(dice1.getScore() + " " + dice2.getScore() + " " + dice3.getScore());

    }

    private void showGameResult() {

        if ((dice1.getScore() == dice2.getScore() && dice2.getScore() == dice3.getScore()) ||
                (dice1.getScore() % 2 == 1 && dice2.getScore() % 2 == 1 && dice3.getScore() % 2 == 1)||
                (dice1.getScore() % 2 == 0 && dice2.getScore() % 2 == 0 && dice3.getScore() % 2 == 0)) {
            System.out.println("You win.");
        } else {
            System.out.println("You lose.");
        }

    }

}
