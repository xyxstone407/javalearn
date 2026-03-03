import java.util.Scanner;

public class work6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入一个整数：");
        int num1 =input.nextInt();
        System.out.print("请输入另一个整数：");
        int num2 = input.nextInt();
        System.out.print("请输入运算方式（1:表示加法,2:表示减法,3:表示乘法,4:表示除法）");
        int way =input.nextInt();
        switch(way){
            case 1-> System.out.print(num1+num2);
            case 2-> System.out.print(num1 - num2);
            case 3-> System.out.print(num1 * num2);
            case 4-> System.out.print(num1/num2);
            default-> System.out.print("输入错误");

        }

    }
}
