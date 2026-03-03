import java.util.Random;

public class test3 {
    public static void main(String[] args) {
        char[] chs = new char[52];
        String result = "";
        Random r = new Random();
        for (int i = 0; i < chs.length; i++) {
            if (i <= 25) {
                chs[i] = (char) (97 + i);

            } else {
                chs[i] = (char) (65 + i - 26);

            }


        }
        for (int i = 0; i < 4; i++) {
            int randomIndex = r.nextInt(chs.length);
            result = result + chs[randomIndex];
        }
        int number = r.nextInt(10);
        result = result + number;
        System.out.println("随机验证码为：" + result);

    }
}
