package test;

import java.util.Scanner;

public class test16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        while (true) {
            System.out.println("请输入一个字符串");
            str = sc.next();
            boolean flag = check(str);
            if (flag) {
                break;

            } else {
                System.out.println("当前字符串不符合规则，请重新输入");
                continue;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int number =  c - 48;
            String romaNumber = changeRoma(number);
            sb.append(romaNumber);

        }
        System.out.print(sb);

    }

    public static boolean check(String str) {
        if (str.length() > 9) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;


    }

    public static String changeRoma(int number) {
        String[] arr = {" ", "Ⅰ", "Ⅱ", "Ⅲ", "Ⅳ", "Ⅴ", "Ⅵ", "Ⅶ", " Ⅸ", "Ⅹ"};
        return arr[number];
    }


}
