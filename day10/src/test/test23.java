package test;

public class test23 {
    public static void main(String[] args) {
        String str = "Java语言是面向对象的，Java语言是健壮的，Java语言是安全的，Java是高性能的，Java语言是跨平台的";
        String strA ="JAVA";
        int count = couuntStr(str.toLowerCase(),strA.toLowerCase());
        System.out.println("字符串中包含"+strA+"的个数为："+count);
    }
    public static int couuntStr(String str,String strA){
        int count = 0;
        int index =-1;
        while((index = str.indexOf(strA)) != -1){
                count++;
                str = str.substring(index+strA.length());

        }
        return  count;
    }
}
