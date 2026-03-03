package test;

public class test25 {
    public static void main(String[] args) {
        String str = "hello world java interesting";
        int length = 0;
        for (int i = str.length()-1; i >= 0; i--) {
            if (str.charAt(i) != ' '){
                length++;
            } else{
                break;
            }

        }
        System.out.println(length);
    }
}
