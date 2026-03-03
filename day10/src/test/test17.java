package test;

public class test17 {
    public static void main(String[] args) {
        String strA ="abcde";
        String strB = "cdeab";
        String temp = strA;
        System.out.println(check(strA,strB));


    }

    //旋转字符串
    public static String rotate(String str){
        str = str.substring(1)+str.charAt(0);
        return str;
    }
    public static boolean check(String strA,String strB){
        for (int i = 0; i < strA.length(); i++) {
            strA = rotate(strA);
            if (strA.equals(strB))
                return true;
        }
        return false;

    }
}
