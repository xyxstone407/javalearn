
import com.sun.jdi.ArrayReference;

import java.util.Random;

public class work10 {
    public static void main(String[] args) {
        int [] arr = {2,588,888,1000,10000};
        while(arr.length>0) {
            int prize = getOne(arr);
            System.out.println("恭喜你获得了"+prize+"元奖金");
            arr = delete(arr,prize);

        }

    }
    //抽取一个奖项
    public static int getOne(int [] arr){
        Random r = new Random();
        int number = r.nextInt(arr.length);
        return arr[number];
    }
    //删除指定奖项
    public static int[] delete(int [] arr,int number){
         int index = 0;
         int [] newArr = new int [arr.length -1];
         for (int i = 0; i < arr.length; i++) {
            if (arr [i]!= number) {
                newArr[index] = arr[i];
                index++;
            }
        }
        return newArr;
    }
}
