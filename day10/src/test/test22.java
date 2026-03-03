package test;

public class test22 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        String result = getString(arr);
        System.out.println(result);
    }

    public static String getString(int[] arr) {
        String s = "[";
        if (arr.length == 0) {
            return null;
        } else {
            for (int i = 0; i < arr.length; i++) {
                if (i < arr.length - 1) {
                    s += arr[i] + ", ";
                } else {
                    s += arr[i] + "]";
                }
            }
            return s;

        }
    }
}