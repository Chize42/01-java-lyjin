package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int count = 0;

        // 이곳에 코드를 작성하세요.
        int randNum = (int) (Math.random() * 50) + 1;

        while (true) {
            System.out.println("1~50 사이 숫자 입력 :");
            num = scanner.nextInt();
            if(num < randNum){
                System.out.println("UP");
                count++;
            }else if(num > randNum){
                System.out.println("DOWN");
                count++;
            } else {
                System.out.printf("정답입니다! %d번 만에 맞혔습니다.",count);
                break;
            }
        }
    }
}
