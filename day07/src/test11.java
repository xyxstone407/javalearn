public class test11 {
    public static void main(String[] args) {
        int [] [] arr = new int [3] [5];
        arr[0] [0] = 1;
        for (int i = 0; i < arr.length; i++) {
            for (int i1 = 0; i1 < arr[i].length; i1++) {
                System.out.print(arr[i][i1] + " ");
            }System.out.println();
        }
    }
}

