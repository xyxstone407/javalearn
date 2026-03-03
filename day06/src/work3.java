import java.util.Scanner;

public class work3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("请输入第一个整数：");
        int num1 = input.nextInt();
        System.out.println("请输入第二个整数：");
        int num2 = input.nextInt();
        System.out.println("请输入第三个整数：");
        int num3 = input.nextInt();
        int max = getMax(num1,num2,num3);
        int min = getMin(num1,num2,num3);
        int mid = num1 + num2 + num3 - max - min;
        System.out.println("从大到小排序为：" + max + " " + mid + " " + min);

    }public static int getMax(int num1,int num2,int num3){
        int bigger = (num1>num2?num1:num2);
        int biggest = (bigger>num3?bigger:num3);
        return biggest;
    }
    public static int getMin(int num1,int num2,int num3){
        int smaller = (num1<num2?num1:num2);
        int smallest = (smaller<num3?smaller:num3);
        return smallest;
    }
}
