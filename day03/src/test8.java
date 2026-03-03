import java.util.Scanner;

public class test8 {
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        System.out.print("请输入第一只老虎的体重：");
        double firstTigerWeight=input.nextDouble();
        System.out.print("请输入第二只老虎的体重：");
        double sccondTigerWeight=input.nextDouble();
        System.out.print(firstTigerWeight == sccondTigerWeight? "相同" :  "不同");
    }
}
