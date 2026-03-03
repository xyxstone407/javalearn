package test;

import javax.xml.transform.Result;

public class test7 {
    public static void main(String[] args) {
        String result = reverse("abc");
        System.out.println(result);

    }

    public static String reverse(String str) {
        String result = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            char c = str.charAt(i);
            result+=c;
        }
        return result;
    }
}
