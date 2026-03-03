public class test6 {
    public static void main(String[] args) {
        int a = 10;
        int b = 10;
        boolean result = ++a < 5 & ++b < 5;
        System.out.println("a=" + a); // 11
        System.out.println("b=" + b); // 10
        System.out.println("result=" + result); // false
    }
}
