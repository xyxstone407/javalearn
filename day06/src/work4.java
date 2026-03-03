import java.util.Scanner;

public class work4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数：");
        double num1 = sc.nextInt();
        System.out.println(abs(num1));

    }public static double abs(double num){
        if(num<0){
            num=-num;
        }else{
            num = num;
        }
        return num;

    }}
