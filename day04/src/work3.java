import java.util.Scanner;

public class work3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入本金：");
        double  principal = sc.nextDouble();
        System.out.print("存入年限：");
        double year = sc.nextInt();
        double getMoney = 0;
        if(year == 1){
            double rate = 0.0225;
             getMoney = principal+principal*year*rate;

        }else if(year == 2){
            double rate = 0.027;
             getMoney = principal+principal*year*rate;
        }else if(year == 3){
            double rate = 0.0325;
             getMoney = principal+principal*year*rate;

        }else if(year == 5){
            double rate = 0.036;
             getMoney = principal+principal*year*rate;
        }
        System.out.println("本息合计为："+ getMoney);


    }
}
