package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int menu = 0;
        int num = 0;
        int sum = 0;
        // 이곳에 코드를 작성하세요.
        while(true){
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
            System.out.println("메뉴 번호 입력: ");
            menu = scanner.nextInt();
            if(menu == 0){
                break;
            }
            if(menu <0 || menu > 3){
                System.out.println("잘못된 메뉴 번호입니다");
                continue;
            }
            System.out.println("수량 입력: ");
            num = scanner.nextInt();
            if(num < 1){
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }
            if(menu == 1){
                sum += 3000*num;
            }else  if(menu == 2){
                sum += 3500*num;
            }else if(menu == 3){
                sum += 4000*num;
            }
        }
        System.out.printf("총 추문 금액: %d원\n",sum);
        double discount = sum*0.1;
        if(sum >=15000){
            System.out.printf("할인 금액: %.0f원\n",discount);
        }else {
            System.out.print("할인 금액: 0원\n");
        }
        System.out.printf("최종 결제 금액: %.0f원\n",sum - discount);
    }
}
