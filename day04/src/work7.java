import java.util.Scanner;

public class work7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入一个数字：");
        int num1 = input.nextInt();
        System.out.print("请输入另一个数字：");
        int num2 = input.nextInt();
        int max = (num1>num2)?num1 : num2;
        int min =(num1<num2)? num1 : num2;
        int sum =0;
        for(int i=min; i<=max;i++){
            sum +=i;

        }System.out.println(sum);


    }
}
