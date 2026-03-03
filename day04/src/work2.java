import java.util.Scanner;

public class work2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入一个整数：");
        int num1 = input.nextInt();
        System.out.print("请输入第二个整数：");
        int num2 = input.nextInt();
        System.out.print("请输入第三个整数：");
        int num3 = input.nextInt();
        if(num1>num2 && num1>num3){
            System.out.println("最大值为："+ num1);
        }else if(num2>num1 && num2>num3){
            System.out.println("最大值为："+ num2);
        }else{
            System.out.println("最大值为："+ num3);
        }
    }
}
