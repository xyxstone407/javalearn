package test;

public class test9 {
    public static void main(String [] args){
        String phoneNumber = "17359595509";
        String start = phoneNumber.substring(0, 3);
        String end = phoneNumber.substring(7);
        System.out.println(start+"****"+end);
    }
}
