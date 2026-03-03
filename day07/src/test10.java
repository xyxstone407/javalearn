public class test10 {
    public static void main(String[] args) {
        int [] [] arr1 = {
                {1,2,3,4},
                {4,5,6,7,8}
        };
        for (int i = 0; i < arr1.length; i++) {
            for (int i1 = 0; i1 < arr1[i].length; i1++) {
                System.out.print(arr1[i][i1] + " ");
            }System.out.println();
        }


    }
}
