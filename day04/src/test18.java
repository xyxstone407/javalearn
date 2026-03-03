import java.util.Scanner;

public class test18 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("请输入一个整数：");
        int num1 = input.nextInt();
        System.out.print("请输入另一个整数：");
        int num2 = input.nextInt();
        int sum = 0;
        while(num1>=num2){
            num1 -=num2;
            sum++;
        }
        System.out.println(sum);
        System.out.println(num1);


    }
}
