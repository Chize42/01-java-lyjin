package ch08;

// 첫달에 1원을 받고 매달 두 배씩 받을 때
// 몇달이 지나야 급여가 1억을 넘기는가?
public class WhileSalaryTest {
    public static void main(String[] args) {
        int salary = 1;
        int month = 1;
        int sum = 0;

        while(salary <= 100000000) {
            salary *= 2;
            month++;
            sum += salary;
            System.out.println(month +" 개월차 월급은 "+salary+"원 입니다.");
        }
        System.out.println("총 급여는 "+sum+"원");
    }
}
