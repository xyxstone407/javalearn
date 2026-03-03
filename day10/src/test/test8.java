package test;

import java.util.Scanner;

public class test8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int money;
        int number = 0;
        String  capitalNumber = "";
        while (true) {
            System.out.println("请输入金额：");
            money= sc.nextInt();
            if (money >= 0) {
                break;
            }else{
                System.out.println("金额无效，请重新输入");
            }
        }
        //获取中文数字
        while(money>0){
            number = money%10;
            money = money / 10;
            String result = getCapitalNumber(number);
            capitalNumber = result+capitalNumber;
        }
        //反转得到正确的中文数字`
        //String result = reverse(capitalNumber);
        while(capitalNumber.length()<7) {

            capitalNumber = "零" + capitalNumber;

        }
        String [] arr ={"佰","拾","万","仟","佰","拾","元"};
        //System.out.println(result);
        for (int i = 0; i < capitalNumber.length(); i++) {
            char c = capitalNumber.charAt(i);
            System.out.print(c);
            System.out.print(arr[i]);

        }



    }
    public static String getCapitalNumber(int number) {
        String [] str = {"零","壹","贰","叁","肆","伍","陆","柒","捌","玖"};
        String result = str[number];
        return result;
    }

    public static String reverse(String str) {
        String result = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            char c = str.charAt(i);
            result+=c;
        }
        return result;
    }

}