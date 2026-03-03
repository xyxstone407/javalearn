import java.util.Random;

public class work3 {
    public static void main(String[] args) {
        Random r = new Random();
        int[] arr = new int[6];
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            int number = r.nextInt(100);
            arr[i] = number;

        }
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

        }

        System.out.println(sum);

    }

}
