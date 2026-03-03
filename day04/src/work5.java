import java.util.Scanner;

public class  work5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入您的税前工资：");
        double salaryBeforeTax = input.nextDouble();
        double threeInsurancesEndowment = salaryBeforeTax * 0.10;
        double afterSlary = salaryBeforeTax - threeInsurancesEndowment;
        double shuiPart = afterSlary-5000;
        double salaryAfterTax = 0;
        double shui = 0;
        if(afterSlary > 5000 ){
            if(shuiPart > 0 && shuiPart <= 3000){
                shui = afterSlary*0.03;

            }else if(shuiPart >3000 && shuiPart <= 12000) {
                shui = 3000 * 0.03 + (shuiPart - 3000) * 0.1;
            }else if(shuiPart > 12000 && shuiPart <= 25000) {
                shui = 3000 * 0.03 + 9000 * 0.1 + (shuiPart - 12000) * 0.2;
            }else if(shuiPart > 25000 && shuiPart <= 35000) {
                shui = 3000*0.03 + 9000*0.1 +13000*0.2 + (shuiPart - 25000) * 0.25;
            }else if(shuiPart > 35000 && shuiPart <= 55000) {
                shui = 3000*0.03 + 9000*0.1 +13000*0.2 +10000*0.25 + (shuiPart - 35000) * 0.3;
            }else if(shuiPart > 55000 && shuiPart <= 80000) {
                shui = 3000*0.03 + 9000*0.1 +13000*0.2 +10000*0.25 +20000*0.3 + (shuiPart - 55000) * 0.35;
            }else{
                shui = 3000*0.03 + 9000*0.1 +13000*0.2 +10000*0.25 +20000*0.3 +25000*0.35 + (shuiPart - 80000) * 0.45;
            }afterSlary = afterSlary - shui;
            System.out.print("您所交税为："+ shui);
            System.out.println(" 税后工资为："+ afterSlary);
        }else{
            System.out.println("您无需缴税，税后工资为："+ afterSlary);
        }
    }

}
