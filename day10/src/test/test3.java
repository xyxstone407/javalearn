package test;

import java.util.Scanner;

public class test3 {
    public static void main(String[] args) {
        //定义正确账号密码
        String rightUserName = "xyxstone";
        String rightPassword = "xyx20060407..";
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入您的账号");
            String userName = sc.next();
            System.out.println("请输入您的密码");
            String password = sc.next();
            if (userName.equals(rightUserName) && password.equals(rightPassword)) {
                System.out.println("用户登录成功");
                break;
            } else {
                if (i==2){
                    System.out.println("账户已被锁定");
                }else{
                    System.out.println("用户名或密码有误，还剩下"+(2-i)+"次机会");
                }
            }
        }

    }
}
