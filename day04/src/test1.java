import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("请输入你的酒量");
        int wine= input.nextInt();
        if(wine>2){
            System.out.println("小伙子不赖") ;
        }
    }


}
