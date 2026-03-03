import java.util.Scanner;

public class test9 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("请输入按键（1-4）：");
        int key = input.nextInt();
        switch (key){
            case 1-> System.out.println("机票查询");
            case 2-> System.out.println("机票预订");
            case 3-> System.out.println("机票改签");
            //case 4-> System.out.println("退出服务");
            default-> System.out.println("退出服务");
        }
    }
}
