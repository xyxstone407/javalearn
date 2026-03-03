package test;

import java.util.Random;

public class test19 {
    public static void main(String[] args) {
        char[] arr = new char[52];
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            if (i <= 25) {
                arr[i] = (char) (97 + i);
            } else {
                arr[i] = (char) (65 + i - 26);
            }
        }
        for (int i = 0; i < 4; i++) {
            int number = r.nextInt(arr.length);
            sb.append(arr[number]);
        }
        int number = r.nextInt(10);
        sb.append(number);
        char[] arr1 = sb.toString().toCharArray();
        for (int i = 0; i < arr1.length; i++) {
            int index = r.nextInt(arr1.length);
            char temp = arr1[i];
            arr1[i] = arr1[index];
            arr1[index] = temp;
        }
        String result = new String(arr1);
        System.out.println(result);

    }
}
