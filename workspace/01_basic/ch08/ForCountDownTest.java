package ch08;

// 10부터 1까지 카운트다운
public class ForCountDownTest {
    public static void main(String[] args) throws InterruptedException {

        for(int i = 10;i>0;i--){
            System.out.println(i);
            Thread.sleep(1000);
        }

    }
}
