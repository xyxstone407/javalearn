import java.util.Scanner;

public class test8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("请输入星期几的数字（1-7）：");
        int day = input.nextInt();
        switch (day){
            case 1->
                System.out.println("跑步");

            case 2 ->
                System.out.println("游泳");

            case 3->
                System.out.println("慢走");

            case 4->
                System.out.println("动感单车");

            case 5->
                System.out.println("拳击");

            case 6->
                System.out.println("爬山");

            case 7->
                System.out.println("好好吃一顿");

            default->
                System.out.println("输入错误");


        }
    }
}

