public class work2 {
    public static void main(String[] args){
        int max = getMax(10,20,30);
        System.out.println("The biggest number is: " + max);

    }public static int getMax(int num1,int num2,int num3){
        int bigger = (num1>num2?num1:num2);
        int biggest = (bigger>num3?bigger:num3);
        return biggest;
    }




}
