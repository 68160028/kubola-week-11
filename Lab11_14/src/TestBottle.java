public class TestBottle {
    public static void main(String[] args) {
        Bottle b1, b2;
        b1 = new Bottle(3, 0);
        b2 = new Bottle(5, 0);
        System.out.println("------------ Start -----------");
        b1.showInfo();
        b2.showInfo();

        System.out.println("---- Step1 : Fill b2 ----");
        b2.filled();
        b1.showInfo();
        b2.showInfo();
        System.out.println(" ");

        System.out.println("---- Step2 : Pour b2 in b1 until b1 full ----");
        b2.pourUntilFull(b1);
        b1.showInfo();
        b2.showInfo();
        System.out.println("You will get 2 liters of water in a 5-liter bottle.");

    }
}