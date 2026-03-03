import java.util.Scanner;

public class work4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入一个整数：");
        int number1= input.nextInt();
        System.out .print("请输入另一个整数：");
        int number2 = input.nextInt();
        boolean result = (number1+number2)%6==0;
        System.out.println(result);
    }
}
