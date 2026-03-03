import java.util.Scanner;

public class test6 {
    public  static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("your score:");
        int score = input.nextInt();
        if (score>= 0 && score <= 100) {
            if (score >= 95 && score <= 100){
            System.out.print ("bike");

            }else if (score>=90 && score<95) {
            System.out.print("游乐园");
         }else if(score>=80 && score<90){
            System.out.print("变形金刚");
         }else{
            System.out.print("再接再厉");
        }
        }
}}
