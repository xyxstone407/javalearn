import java.util.Scanner;

public class test3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入你身上的钱：");
        int money = input.nextInt();
        if (money>=100){
            System.out.print("吃网红餐厅");
        }else{
            System.out.print("吃沙县小吃");

        }
    }
}
