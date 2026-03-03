import java.util.Arrays;

public class work7 {
    public static void main(String[] args) {
        int [] arr = {23,33,45,66,22,14,56,77,80,34,56};
        int [] brr = new int [arr.length];
        int left =0;
        int right =brr.length-1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0){
                brr[left]=arr[i];
                left++;
               }else  if(arr[i]%2 !=0){
                   brr[right]=arr[i];
                   right--;
                   }
                }
        for (int i = 0; i < brr.length; i++) {
           System.out.print(brr[i]+" ");
        }
            }


                }

