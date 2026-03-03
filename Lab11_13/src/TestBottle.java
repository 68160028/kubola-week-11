public class TestBottle {
    public static void main(String[] args) {
        Bottle b1,b2;
        b1 = new Bottle(3,0);
        b2 = new Bottle(5,0);
        System.out.println("------------ Start -----------");
        b1.showInfo();
        b2.showInfo();

        System.out.println("---- Step1 : Fill b1 ----");
        b1.filled();
        b1.showInfo();
        b2.showInfo();
        System.out.println(" ");

        System.out.println("---- Step2 : Pour all b1 in b2 ----");
        b1.pourAll(b2);
        b1.showInfo();
        b2.showInfo();
        System.out.println(" ");

        System.out.println("---- Step3 : Fill b1 ----");
        b1.filled();
        b1.showInfo();
        b2.showInfo();
        System.out.println(" ");

        System.out.println("---- Step4 : Pour b1 in b2 until b2 full ----");
        b1.pourUntilFull(b2);
        b1.showInfo();
        b2.showInfo();
        System.out.println(" ");

        System.out.println("---- Step5 : Pour all b2 ----");
        b2.pourAll();
        b1.showInfo();
        b2.showInfo();
        System.out.println(" ");

        System.out.println("---- Step6 : Pour all b1 in b2 ----");
        b1.pourAll(b2);
        b1.showInfo();
        b2.showInfo();
        System.out.println(" ");

        System.out.println("---- Step7 : Fill b1 ----");
        b1.filled();
        b1.showInfo();
        b2.showInfo();
        System.out.println(" ");

        System.out.println("---- Step8 : Pour all b1 in b2 ----");
        b1.pourAll(b2);
        b1.showInfo();
        b2.showInfo();

    }
}


