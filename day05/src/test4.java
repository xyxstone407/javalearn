import java.util.Scanner;

public class test4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入一个正整数：");
        int number = input.nextInt();
        for(int i =2; i <= number-1;i++){
            if(number%i==0){
                System.out.print(number+"不是素数");
                break;
            }
        }System.out.print(number+"是素数");





    }
}
