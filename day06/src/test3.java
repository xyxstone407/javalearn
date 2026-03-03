public class test3 {
    public static void main(String[] args){
        int sum1 =getSum(10,20,40);
        int sum2 =getSum(20,50,40);
        int sum3 =getSum(20,50,40);
        int sum4 =getSum(20,50,40);
        System.out.println(sum1+sum2+sum3+sum4);
    }
public static int getSum(int num1, int num2, int num3){
        int result = num1 + num2 + num3;
        return result;
}
    }
