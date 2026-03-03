import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个三位整数");
        int number=sc.nextInt();
        int bai=number/100%10;
        int shi=number/10%10;
        int ge=number%10;
        System.out.println(bai*100+shi*10+ge);




    }
}
