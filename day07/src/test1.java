import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("请输入机票的原价：");
        double price = input.nextDouble();
        System.out.println("请输入机票的月份：");
        int month = input.nextInt();
        System.out.println("请输入机票的舱位（头等舱为1/经济舱为0）：");
        int type = input.nextInt();
        if (month >= 5 && month <= 10) {
            if (type == 1) {
                price = price * 0.9;
            } else if (type == 0) {
                price = price * 0.85;

            }
        } else if (month >= 1 && month <= 4 || month >= 11 && month <= 12) {
            if (type == 1) {
                price = price * 0.7;
            } else if (type == 0) {
                price = price * 0.65;

            }
            System.out.println("机票的最终价格为：" + price);
        }
    }
}