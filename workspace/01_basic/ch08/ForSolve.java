package ch08;

public class ForSolve {
    public static void main(String[] args) {
        int sum = 0;
        //1~100합계
        for(int i=1;i<=100;i++){
            sum += i;
        }
        System.out.println(sum);

        //1~100홀수합계
        sum = 0;
//        for(int i=1;i<=100;i++){
//            if(i%2==1){
//                sum += i;
//            }
//        }
        //컨티뉴 활용한 경우
//        if(i%2==0){
//            continue;
//        }
//        sum += i;
        for(int i=1;i<=100;i+=2){
            sum += i;
        }
        System.out.println(sum);
        //1~100짝수합계
        sum=0;
//        for(int i=1;i<=100;i++){
//            if(i%2==0){
//                sum += i;
//            }
//        }
        for(int i=0;i<=100;i+=2){
            sum += i;
        }
        System.out.println(sum);
    }
}
