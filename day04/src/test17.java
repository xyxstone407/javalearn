import java.util.Scanner;

public class test17 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("请输入一个整数");
        int num = input.nextInt();
        int x = 0;
        int temp = num;
        while(num!= 0){
            int ge = num%10;
            num = num/10;
            x = x*10 + ge;
        }
        System.out.print(x == temp);
    }

}
