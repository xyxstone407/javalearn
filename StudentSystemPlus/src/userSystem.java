import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class userSystem {
    public static void main(String[] args) {
        ArrayList<User> users = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("欢迎来到学生管理系统");
            System.out.println("请选择操作1登录 2注册 3忘记密码");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> login(users);
                case 2 -> register(users);
                case 3 -> forgetPassword(users);
                case 4 -> {
                    System.out.println("退出系统");
                    System.exit(0);
                }
                default -> System.out.println("输入有误");
            }
        }
    }

    //注册功能
    public static void register(ArrayList<User> users) {
        Scanner sc = new Scanner(System.in);
        String name;
        String password1;
        String id;
        String phoneNumber;
        //录入用户名
        while (true) {
            System.out.println("请输入用户名");
            name = sc.next();
            boolean flag1 = checkUserName(name);
            boolean flag2 = getIndex(users, name) == -1;
            if (!flag1) {
                System.out.println("用户名不合法，请重新输入");
                continue;
            }
            if (!flag2) {
                System.out.println("用户名已存在，请重新输入");
            } else {
                System.out.println("用户名合法且唯一，注册成功");
                break;
            }
        }
        //录入密码
        while (true) {
            System.out.println("请输入密码");
            password1 = sc.next();
            System.out.println("请再次输入密码");
            String password2 = sc.next();
            if (!(password1.equals(password2))) {
                System.out.println("两次密码输入不一致，请重新输入");
                continue;
            } else {
                System.out.println("密码设置成功");
                break;
            }
        }
        //录入身份证
        while (true) {
            System.out.println("请输入身份证号码");
            id = sc.next();
            boolean flag3 = checkId(id);
            if (!flag3) {
                System.out.println("身份证不合法，注册失败");
                continue;
            } else {
                System.out.println("身份证合法，注册成功");
                break;
            }
        }
        //录入手机号
        while (true) {
            System.out.println("请输入手机号");
            phoneNumber = sc.next();
            boolean flag4 = checkPhoneNumber(phoneNumber);
            if (!flag4) {
                System.out.println("输入的手机号不合法，请重新输入");
                continue;
            } else {
                System.out.println("手机号合法，注册成功");
                break;
            }
        }
        User u = new User();
        u.setUserName(name);
        u.setPassword(password1);
        u.setId(id);
        u.setPhoneNumber(phoneNumber);
        users.add(u);
        System.out.println("用户注册成功");
        printarry(users);

    }

    //登录功能
    public static void login(ArrayList<User> users) {
        Scanner sc = new Scanner(System.in);
        int count = 1;
        while (true ) {
            System.out.println("请输入用户名");
            String name = sc.next();
            System.out.println("请输入密码");
            String password = sc.next();
            String generatedCode = generateCode();
            System.out.println("验证码为：" + generatedCode);
            boolean result = isRegistered(users,name);
            if(count >=3){
                System.out.println("错误次数过多，请联系管理员");
                break;
            }
            if(!result){
                System.out.println("用户未注册，请先注册");
                break;
            }
            System.out.println("请输入验证码");
            String code = sc.next();
            if(! code.equalsIgnoreCase(generatedCode)){
                System.out.println("验证码输入错误，请重新输入");
                continue;
            }
            int index = getIndex(users, name);
            String correctPassword = users.get(index).getPassword();
            if(! password.equals(correctPassword)){
                count++;
                System.out.println("密码输入错误，请重新输入,当前剩余"+(3 - count)+"次机会");
                continue;
            }else{
                System.out.println("登录成功");
                break;
            }
        }
    }
    //忘记密码功能
    public static void forgetPassword(ArrayList<User> users) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入用户名");
            String name = sc.next();
            int index =getIndex(users, name);
            if(index == -1){
                System.out.println("用户未注册，请先注册");
                break;
            }
            System.out.println("请输入身份证号码");
            String id = sc.next();
            System.out.println("请输入手机号");
            String phoneNumber = sc.next();
            String correctId = users.get(index).getId();
            String correctPhoneNumber = users.get(index).getPhoneNumber();
            if (!((id.equalsIgnoreCase(correctId))  && phoneNumber.equals(correctPhoneNumber))){
                System.out.println("身份验证失败，无法修改密码");
                continue;
            }else{
                System.out.println("身份验证成功，请输入新密码");
                String newPassword = sc.next();
                users.get(index).setPassword(newPassword);
                System.out.println("密码修改成功");
                printarry(users);
                break;
            }
        }


    }

    //打印用户信息
    public static void printarry(ArrayList<User> users) {
        for (int i = 0; i < users.size(); i++) {
            System.out.println("用户名：" + users.get(i).getUserName() + " 密码：" + users.get(i).getPassword() + " 身份证：" + users.get(i).getId() + " 手机号：" + users.get(i).getPhoneNumber());
        }
    }

    //检查用户名是否合法
    public static boolean checkUserName(String name) {
        if (name.length() > 15 || name.length() < 3) {
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9'))) {
                return false;
            }
        }
        int number = 0;
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if ((c > 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                number++;
                break;
            }
        }
        return number > 0;
    }

    //检查身份证是否合法
    public static boolean checkId(String id) {
        if (id.length() != 18) {
            return false;
        }
        for (int i = 0; i < id.length() - 1; i++) {
            char c = id.charAt(i);
            if (!(c >= '0' && c <= '9')) {
                return false;

            }
            char first = id.charAt(0);
            if (first == '0') {
                return false;
            }
            char last = id.charAt(17);
            if (!((last >= '0' && last <= '9') || last == 'X' || last == 'x')) {
                return false;
            }

        }
        return true;
    }

    //检查手机号是否合法
    public static boolean checkPhoneNumber(String phoneNumber) {
        if (phoneNumber.length() != 11) {
            return false;
        }
        char first = phoneNumber.charAt(0);
        if (first == '0') {
            return false;
        }
        for (int i = 0; i < phoneNumber.length(); i++) {
            char c = phoneNumber.charAt(i);
            if (!(c >= '0' && c <= '9')) {
                return false;
            }
        }
        return true;
    }


    //得到用户的索引，同时可用于唯一性的判断
    public static int getIndex(ArrayList<User> users, String name) {

        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserName().equals(name)) {
                return i;
            }
        }
        return -1;
    }

    //生成随机验证码
    public static String generateCode() {
        Random r = new Random();
        String code = "";
        ArrayList<Character> letters = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            char lower = (char) ('a' + i);
            char upper = (char) ('A' + i);
            letters.add(lower);
            letters.add(upper);
        }
        for (int i = 0; i < 4; i++) {
            int index = r.nextInt(letters.size());
            char c = letters.get(index);
            code += c;
        }
        int number = r.nextInt(10);
        code += number;
        //打乱验证码顺序
        char[] arr = code.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            int index = r.nextInt(arr.length);
            char temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;

        }
        return new String(arr);

    }
    //验证用户是否已注册
    public static boolean isRegistered(ArrayList<User> users, String userName) {
       return getIndex(users, userName) >= 0;
    }
}


