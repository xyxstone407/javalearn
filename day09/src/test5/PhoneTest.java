package test5;

public class PhoneTest {
    public static void main(String[] args) {
        Phone[] arr = new Phone[3];
        Phone p1 = new Phone("Xiaomi", 1999, "white");
        Phone P2 = new Phone("Iphone", 8999, "blur");
        Phone P3 = new Phone("oppo", 2999, "black");
        arr[0] = p1;
        arr[1] = P2;
        arr[2] = P3;
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            Phone phone = arr[i];
            sum += phone.getPrice();
        }
        double avg = sum / arr.length;
        System.out.println("三部手机价格的平均值为："+avg);
    }
}
