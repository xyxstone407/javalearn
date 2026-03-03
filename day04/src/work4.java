import java.util.Scanner;

public class work4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("请输入顾客的类别（0表示普通顾客，1表示会员）:");
        int type = input.nextInt();
        System.out.print("请输入购买金额：");
        int money = input.nextInt();
        double price = 0;
        if(type == 1 && money >=200){
            price = money*0.75;
        }else if(type == 1 && money <200) {
            price = money * 0.8;
        }else if(type == 0 && money>=100){
            price =money*0.9;
        }else{
            price = money;
        }System.out.println(" 最终价格为："+ price);
    }
}
