public class work9 {
    public  static void main(String[] args){
        int [] arr ={1,2,3,4,5,6,7,8,9};
        int [] newArr = copyOfRange(arr,2,5);
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i] + " ");
        }
    }public static int [] copyOfRange(int[] arr,int from, int to){
        int index = 0;
        int [] newArr = new int[to - from ];
        for (int i = from; i < to; i++) {
            newArr[index] = arr[i];
            index++;
        }return newArr;
    }
}
