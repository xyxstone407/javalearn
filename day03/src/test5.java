import java.util.Scanner;

public class test5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入你的时髦程度：");
        int myFashion = input.nextInt();
        System.out.print("请输入你的相亲对象的时髦程度：");
        int dateFashion = input.nextInt();
        boolean result= myFashion > dateFashion;
        System.out.println(result);
    }
}
