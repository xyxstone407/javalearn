package test;

import java.util.Random;
import java.util.Scanner;

public class test18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入任意字符串");
        String str = sc.next();
        Random rand = new Random();
        char[] arr = str.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            int number = rand.nextInt(arr.length);
            char temp =arr[i];
            arr[i] = arr[number];
            arr[number] = temp;
        }
        System.out.print(arr);

        }
    }

