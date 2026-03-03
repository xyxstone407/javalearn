package test;

import java.util.ArrayList;
import java.util.Scanner;

public class test5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<User> list = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            User u = new User();
            System.out.println("请输入id");
            String id = sc.next();
            System.out.println("请输入用户名");
            String name = sc.next();
            System.out.println("请输入密码");
            String password = sc.next();
            u.setId(id);
            u.setUsername(name);
            u.setPassword(password);
            list.add(u);


        }
        System.out.println("请输入要查找的id");
        String id = sc.next();
        boolean result = contains(list, id);
        if (result) {
            System.out.println("存在");
        } else {
            System.out.println("不存在");
        }


    }
    public static boolean contains(ArrayList<User> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getId().equals(id)){
                return true;
            }
        }
        return false;
    }
}
