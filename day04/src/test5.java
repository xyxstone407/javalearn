import java.util.Scanner;

public class test5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入你的票号");
        int ticket = input.nextInt();
        if (ticket>0 && ticket<=100){

        if(ticket%2==0 ){
            System.out.print("left");
        }else{
            System.out.print("right");
        }


    }

}    }