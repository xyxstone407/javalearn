public class work5 {
    public static void main(String[] args){
        double [] score = {72, 89, 65, 87, 91, 82, 71, 93, 76, 68};
        double sum = 0;
        for (int i = 0; i < score.length; i++) {
          sum += score[i];
        }System.out.println("学生的平均成绩为："+sum/score.length);

    }
}
