import java.util.Scanner;

public class test14 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("请输入起始数字：");
        int start = input.nextInt();
        System.out.print("请输入结束数字：");
        int end = input.nextInt();
        int sum = 0;
        for(int i =start; i>= start && i<= end;i++){
            if (i%3 == 0 && i % 5 == 0){
                sum++;

            }
            System.out.println("总和为："+ sum);
        }



    }
}
