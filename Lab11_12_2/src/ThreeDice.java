public class ThreeDice {

    public static void main(String[] args) {

        Dice dice1,dice2,dice3;

        dice1 = new Dice();
        dice2 = new Dice();
        dice3 = new Dice();

        dice1.score = (int)(Math.random() * 6) + 1;
        dice2.score = (int)(Math.random() * 6) + 1;
        dice3.score = (int)(Math.random() * 6) + 1;

        System.out.println(dice1.score + " " + dice2.score + " " + dice3.score);

        if ((dice1.score == dice2.score && dice2.score == dice3.score) ||
                (dice1.score % 2 == 1 && dice2.score % 2 == 1 && dice3.score % 2 == 1) ||
                (dice1.score % 2 == 0 && dice2.score % 2 == 0 && dice3.score % 2 == 0)){
            System.out.println("You win.");
        } else {
            System.out.println("You lose.");
        }

    }

}
