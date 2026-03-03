public class test8 {
    public static void main(String[] args) {
        int [] arr = {1,2,4,66,7657,3433,21,45};
        boolean result = contains(arr,32323232);
        System.out.println(result);
    }
    public static boolean contains(int[]arr,int number){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == number){
                return true;
            }
        }return false;
    }
}
