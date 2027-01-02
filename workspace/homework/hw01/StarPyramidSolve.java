package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int floor = 0;
        do{
            System.out.println("피라미드 층수 입력(1~10) : ");
            floor = scanner.nextInt();
            if(floor < 1||floor > 10){
                System.out.println("1~10 사이의 숫자를 입력해 주세요.");
            }else{
                for(int i = 1; i <= floor; i++){
                    for(int k =1; k <= floor-i; k++){
                        System.out.print(" ");
                    }
                    for(int j = 1; j <= 2 * i -1; j++){
                        System.out.print("*");
                    }
                    System.out.println();
                }
            }
        }while(floor>=0);
    }
}
