import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;


public class test9 {
    public static void main(String[] args) {
        int[] arr = getNumber();
        System.out.println("==================中奖号码=================");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("==================中奖号码=================");
        int[] userInputNumber = userNumber();
        int redCount = 0;
        int blueCount = 0;
        //统计红球命中个数
        for (int i = 0; i < userInputNumber.length - 1; i++) {
            int redNumber = userInputNumber[i];
            for (int i1 = 0; i1 < arr.length - 1; i1++) {
                if (arr[i1] == redNumber) {
                    redCount++;
                    break;
                }
            }
        }
        //统计蓝球命中个数
        if (userInputNumber[userInputNumber.length - 1] == arr[arr.length - 1]) {
            blueCount++;
        }
        System.out.println(redCount);
        System.out.println(blueCount);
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
        }else{
            System.out.println("谢谢参与！");
        }
    }
    //添加用户所购买的彩票号码
    public static int[] userNumber() {
        int[] arr = new int[7];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 6; ) {
            System.out.println("请输入您的红球号码（1-33）：");
            int redNumber = sc.nextInt();
            if (redNumber <= 33 && redNumber >= 1) {
                boolean flag = contains(arr, redNumber);
                if (!flag) {
                    arr[i] = redNumber;
                    i++;
                } else {
                    System.out.println("红球号码重复，请重新输入！");
                }
            } else {
                System.out.println("红球输入错误，请重新输入！");
            }
        }
        System.out.println("请输入您的蓝球号码（1-16）：");
        while (true) {
            int blueNumber = sc.nextInt();
            if (blueNumber <= 16 && blueNumber >= 1) {
                arr[arr.length - 1] = blueNumber;
                break;
            } else {
                System.out.println("蓝球号码输入错误，请重新输入！");
            }
        }
        return arr;
    }

    //生成中奖号码
    public static int[] getNumber() {
        int[] arr = new int[7];
        Random r = new Random();
        //生成红球号码, 并添加到数组当中
        for (int i = 0; i < 6; ) {
            int redNumber = r.nextInt(33) + 1;
            boolean flag = contains(arr, redNumber);
            if (!flag) {
                arr[i] = redNumber;
                i++;
            }
        }
        //生成蓝球号码，并添加到数组当中
        int blueNumber = r.nextInt(16) + 1;
        arr[arr.length - 1] = blueNumber;
        return arr;


    }

    //判断抽出的红球号码是否重复
    public static boolean contains(int[] arr, int number) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                return true;
            }
        }
        return false;
    }


}



