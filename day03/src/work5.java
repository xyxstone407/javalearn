import java.util.Scanner;

public class work5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入一个三位数");
        int number = input.nextInt();
        int bai = number/100%10;
        int shi = number/10%10;
        int ge = number%10;
        int sum=bai+shi+ge;
        System.out.println("和为"+sum);
    }
}
