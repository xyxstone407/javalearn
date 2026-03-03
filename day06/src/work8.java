public class work8 {
    public static void main(String[] args){
        int [] arr = {1,2,3,4,5,6,7,8,9};
        int [] newArr = copyOf(arr,20);
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i]+" ");
        }

    }public static int[] copyOf(int [] arr,int newLength){
        int [] newArr = new int [newLength];
        int copyCount = Math.min(newLength,arr.length);
        for (int i = 0; i < copyCount; i++) {
            newArr[i] = arr[i];
        }return newArr;
    }


}

