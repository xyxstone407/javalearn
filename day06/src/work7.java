public class work7 {
    public static void main(String[] args) {
        int arr[] = {23, 33, 45, 67, 88, 12, 856, 7, 65, 64, 76};
        fill(arr, 3, 7, 888);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static int[] fill(int[] arr, int fromIndex, int toIndex, int value) {
        for (int i = fromIndex; i < toIndex; i++) {
            arr[i] = value;

        }
        return arr;
    }
}
