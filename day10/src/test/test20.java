package test;

import java.util.Scanner;

public class test20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String str = sc.nextLine();
        String str1 = str.toLowerCase();
        int letters = 0;
        int digits = 0;
        for (int i = 0; i < str1.length(); i++) {
            char ch = str1.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                letters++;
            } else if (ch >= '0' && ch <= '9') {
                digits++;
            }
        }
        System.out.println("字母的数量为："+letters);
        System.out.println("数字的数量为："+digits);
    }
}