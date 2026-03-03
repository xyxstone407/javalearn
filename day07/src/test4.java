import java.util.Scanner;

public class test4 {
    public static void main(String[] args) {
        int[] scores = getScore();
        int max = getMax(scores);
        int min = getMin(scores);
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        int sum1 = sum - max - min;
        double average = sum1 / (scores.length - 2.0);
        System.out.println("最终得分为：" + average);


    }

    public static int[] getScore() {
        int[] scores = new int[6];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < scores.length;) {
            System.out.println("请输入评委的打分：");
            int score = sc.nextInt();
            if (score>=0 && score <=100) {
                scores[i] = score ;
                i++;
            }else{
                System.out.print("输入错误，请重新输入！");

            }
        }
        return scores;

    }

    public static int getMax(int[] scores) {
        int max = scores[0];
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
        }
        return max;
    }

    public static int getMin(int[] scores) {
        int min = scores[0];
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < min) {
                min = scores[i];
            }
        }
        return min;
    }
}
