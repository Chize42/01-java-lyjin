package ch08;

public class ForSalaryTest {
    public static void main(String[] args) {
        long salary = 1;


        for(int month = 1; month <=36; month++) {
            salary *= 2;
            System.out.println(salary);
        }
        System.out.println("3년째 되는 달의 월급은 "+salary+"원");
    }
}
