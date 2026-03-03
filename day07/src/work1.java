import java.util.Random;
import java.util.Scanner;

public class work1 {
    public static void main(String[] args) {
        int[] arr = getNumber();
        System.out.println("===================");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("===================");
        int[] userNumber = getUserNumber();
        int redCount = 0;
        int blueCount = 0;
        //统计红球命中个数
        for (int i = 0; i < userNumber.length - 1; i++) {
            int redNumber = userNumber[i];
            for (int j = 0; j < arr.length - 1; j++) {
                if (redNumber == arr[j]) {
                    redCount++;
                    break;
                }
            }
        }
        //统计蓝球命中个数
        if (userNumber[userNumber.length - 1] == arr[arr.length - 1]) {
            blueCount++;
        }
        if (redCount == 6 && blueCount == 1) {
            System.out.println("恭喜您，获得一等奖，奖金1000万元！");
        } else if (redCount == 6 && blueCount == 0) {
            System.out.println("恭喜您，获得二等奖，奖金500万元！");

        } else if (redCount == 5 && blueCount == 1) {
            System.out.println("恭喜您，获得三等奖，奖金3000元！");
        } else if ((redCount == 5 && blueCount == 0) || (redCount == 4 && blueCount == 1)) {
            System.out.println("恭喜您，获得四等奖，奖金200元！");
        } else if ((redCount == 4 && blueCount == 0) || (redCount == 3 && blueCount == 1)) {
            System.out.println("恭喜您，获得五等奖，奖金10元！");
        } else if ((redCount == 2 && blueCount == 1) || (redCount == 1 && blueCount == 1) || (redCount == 0 && blueCount == 1)) {
            System.out.println("恭喜您，获得六等奖，奖金5元！");
        } else {
            System.out.println("谢谢参与！");
        }
    }

    //获取中奖的所有号码
    public static int[] getNumber() {
        int[] arr = new int[7];
        Random r = new Random();
        //获取红球的号码
        for (int i = 0; i < arr.length - 1; ) {
            int number = r.nextInt(33) + 1;
            boolean flag = contains(arr, number);
            if (!flag) {
                arr[i] = number;
                i++;
            }

        }
        //获取蓝球的号码
        int blueNumber = r.nextInt(16) + 1;
        arr[arr.length - 1] = blueNumber;
        return arr;
    }

    //检验抽出的号码是否重复
    public static boolean contains(int[] arr, int number) {
        for (int i = 0; i < arr.length; i++) {
            if (number == arr[i]) {
                return true;
            }
        }
        return false;
    }

    //获取用户的号码
    public static int[] getUserNumber() {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[7];
        //获取红球号码
        for (int i = 0; i < arr.length - 1; ) {
            System.out.println("请输入您的红球号码（1-33）:");
            int redNumber = sc.nextInt();
            if (redNumber >= 1 && redNumber <= 33) {
                boolean flag = contains(arr, redNumber);
                if (!flag) {
                    arr[i] = redNumber;
                    i++;
                } else {
                    System.out.println("您输入的红球号码重复，请重新输入！");
                }
            } else {
                System.out.println("您输入的红球号码错误，请重新输入！");
            }
        }
        //获取蓝球号码

        while (true) {
            System.out.println("请输入您的蓝球号码（1-16）:");
            int blueNumber = sc.nextInt();
            if (blueNumber >= 1 && blueNumber <= 16) {
                arr[arr.length - 1] = blueNumber;
                break;

            } else {
                System.out.println("您输入的蓝球号码错误，请重新输入！");
            }
        }
        return arr;

    }


}
