package ch08;

public class ForStarTest {
    public static void main(String[] args) {
            star1();
            star2();
            star3();
            star4();
            star5();
        }

    private static void star1() {
        for(int i = 1; i <= 5; i++) {
            for(int j = 0;j <5;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // *
    // **
    // ***
    // ****
    // *****
    private static void star2() {
        for(int i = 1; i <= 5; i++) {
            for(int k = 0;k <i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    private static void star3() {
    }

    private static void star4() {
        for(int i = 1; i <= 5; i++) {
            for(int k = 0;k <5-i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    private static void star5() {
        for(int i = 1; i <= 5; i++) {
            for(int k = 0;k <5-i;k++){
                System.out.print(" ");
            }
            for(int j = 0; j <i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
