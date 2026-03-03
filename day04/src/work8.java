import java.util.Scanner;

public class work8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入一个整数：");
        int num1 = input.nextInt();
        System.out.print("请输入第二个整数：");
        int num2 = input.nextInt();
        int sum = 0;
        int max = (num1>num2)?num1 : num2;
        int min = (num1<num2)? num1 : num2;
        for(int i =num1;i<=max;i++){
            if(i%3==0 && i %5 ==0 ){
                sum++;
            }
        }System.out.println(sum);
    }
}

