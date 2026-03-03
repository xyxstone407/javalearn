public class test7 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 56, 224, 66};
        int max1 = getMax(arr);
        System.out.println(max1);
    }
    public static int getMax(int [] arr){
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]>max){
                max = arr[i];

            }
        }
        return max;
        }
    }


