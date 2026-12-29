package ch07;

public class SwitchTest {
    public static void main(String[] args) {
        int month = 9;

        //vo1
        switch(month){
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
            case 2:
                System.out.println(month + "월의 마지막 날은 28일 입니다.");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
        }

        //vo2
        switch(month){
            case 2:
                System.out.println(month + "월의 마지막 날은 28일 입니다.");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
            default:
                System.out.println(month + "월의 마지막 날은 31일 입니다.");
                break;
        }
    }
}
