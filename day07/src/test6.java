import java.util.Scanner;

public class test6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int number = input.nextInt();
        int length = 0;
        int temp = number;
        while(number !=0){
            number/=10;
            length++;
        }
        int [] arr = new int[length];
        for (int i = length-1; i >=0; i--) {
            int ge = temp % 10;
            arr[i] = ge;
            temp /= 10;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
