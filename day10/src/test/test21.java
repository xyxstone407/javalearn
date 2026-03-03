package test;

import java.util.Scanner;

public class test21 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
         System.out.println("请输入一个身份证号码");
         String id = sc.next();
            boolean flag = isRealId(id);
            if (flag) {
                System.out.println("身份证号码合法");
            } else {
                System.out.println("身份证号码不合法");
            }

    }
    public static boolean isRealId(String str){
        if(str.length() != 18){
            return false;
        }else if(!isNumber(str.substring(1,17)) || !lastChar(str)){
            return false;
        }else if(str.charAt(0) == '0'){
            return false;
        }
        else{
            return true;
        }
    }

    public static boolean isNumber(String str){
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c<'0'  || c>'9'){
                return false;
            }

        }
        return true;
    }
    public static boolean lastChar(String str){
        char c = str.charAt(17);
        if(c<'0' || c>'9' && c !='X'){
            return false;
        }else{
            return true;
        }
    }
}
