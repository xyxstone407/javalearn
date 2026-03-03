public class test2 {
    public static void main(String[] args) {
        int number = 0;
        for (int i = 101; i <= 200; i++) {
            boolean flag = get(i);
            if(flag == true){
                System.out.println(i+"是素数");
                number++;
            }

        }
        System.out.println("素数的个数为："+number);

    }

    public static  boolean get(int i) {
        boolean flag = true;
        for (int j = 2; j <i ; j++) {
            if (i%j == 0){
                flag = false;
                break;
            }
        }
        return flag;

    }
}