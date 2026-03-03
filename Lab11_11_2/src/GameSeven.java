public class GameSeven {
    public static void main(String[] args) {
        Dice d1,d2;
        int total;

        d1 = new Dice();
        d2 = new Dice();

        d1.score = (int)(Math.random() * 6) + 1;
        d2.score = (int)(Math.random() * 6) + 1;

        System.out.println(d1.score + " " + d2.score);

        total = d1.score + d2.score;

        if (total == 7)
            System.out.println("You win.");
        else
            System.out.println("You lose.");
    }
}

