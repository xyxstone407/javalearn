package test;

public class test24 {
    public static void main(String[] args) {
        String num1 = "123";
        String num2 = "456";
        int number1 = getNumber(num1);
        int number2 = getNumber(num2);
        int result = number1*number2;
        System.out.println(result);
    }
    public static int getNumber(String str){
        char [] arr = str.toCharArray();
        int number = 0;
        for (int i = 0; i < arr.length; i++) {
            number = number *10 + tonumber(arr[i]);
        }
        return number;
    }

    public static int tonumber(char str){
        int number = str - '0';
        return number;
    }
}
