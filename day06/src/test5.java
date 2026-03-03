public class test5 {
    public static void main(String[] args) {
        compare(10, 20);
    }

    public static void compare(int n1, int n2) {
        System.out.println(n1 == n2);
        System.out.println("int");
    }

    public static void compare(double d1, int d2) {
        System.out.println(d1 == d2);
        System.out.println("double");
    }

    public static void compare(byte b1, byte b2) {
        System.out.println(b1 == b2);
        System.out.println("byte");
    }

    public static void compare(long l1, int l2) {
        System.out.println(l1 == l2);
        System.out.println("long");
    }


}

