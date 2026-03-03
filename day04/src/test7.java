import java.util.Scanner;

public class test7 {
    public static void main(String[] args) {
        int price = 1000;
        Scanner input = new Scanner(System.in);
        System.out.print("请输入你的会员等级（1-3）：");
        int level = input.nextInt();

        if (level == 1){
            double pay1 = price*0.9;
            System.out.println("你需要支付"+ pay1);
        }else if (level ==2){
            double pay2 = price*0.8;
            System.out.println("你需要支付"+ pay2);
        }else if(level ==3){
            double pay3 = price*0.7;
            System.out.println("你需要支付"+ pay3);
        }else{
            System.out.println("不打折");



        }


    }
}
