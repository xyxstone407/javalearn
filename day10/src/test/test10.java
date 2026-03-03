package test;

public class test10 {
    public static void main(String[] args) {
        String id = "35052520060407191X";
        String year = id.substring(6, 10);
        String month = id.substring(10, 12);
        String day = id.substring(12, 14);
        System.out.println("人物的信息为：");
        System.out.println("出生年月日为"+year+"年"+month+"月"+day+"日");
        char gender = id.charAt(16);
        int number = gender -48;
        if(number %2 ==0){
            System.out.println("性别为女");
        }else{
            System.out.println("性别为男");
        }
    }
}
