import java.util.Scanner;

public class work5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数");
        int num = sc.nextInt();
        System.out.println(num+"的位数是："+getNumber(num));
    }public static int getNumber(int a){
        int number = 0;
        while(a>0){
            a = a/10;
            number++;

        }return number;
    }
}
