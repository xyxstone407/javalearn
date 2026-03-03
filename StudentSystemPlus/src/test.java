import java.util.ArrayList;
import java.util.Random;

public class test {
    static void main() {
        Random r = new Random();
        String code = "";
        ArrayList<Character> letters = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            char lower = (char) ('a' + i);
            char upper = (char) ('A' + i);
            letters.add(lower);
            letters.add(upper);
        }
        System.out.print(letters);
    }
}