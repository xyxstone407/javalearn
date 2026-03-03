import java.util.Random;
import java.util.Scanner;

public class test12 {
    public static void main(String[] args) {
        int [] arr = new int [10];
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            int number = r.nextInt(100)+1;
            arr[i] = number;
            System.out.print(arr[i]+"  ");

        }
        int sum =0;
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];

        }System.out.println("数组中所有数据的和为"+sum);
        int ave= sum/arr.length;
        System.out.println( "数组的平均数为"+ave);
        int sum1 = 0 ;
        for (int i = 0; i < arr.length; i++) {
            if(ave>arr[i]){
                sum1++;
            }




        }System.out.println("比平均数小的数据个数为"+sum1);
    }
}
