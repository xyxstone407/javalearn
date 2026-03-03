import java.util.Scanner;

public class test4 {
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        System.out.print("请输入付款金额：");
        int payMoney = input.nextInt();
        if(payMoney>=600){
            System.out.print("付款成功");
        }else{
            System.out.print("付款失败");
        }
    }


}
