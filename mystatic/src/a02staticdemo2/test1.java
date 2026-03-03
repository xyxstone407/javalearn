package a02staticdemo2;

public class test1 {
    static void main() {
        int [] arr = {1,2,3,4,5};
        String str = ArrayUtil.printarr(arr);
        System.out.println(str);
        double avg = ArrayUtil.getAverage(arr);
        System.out.println("平均值："+avg);
    }
}
