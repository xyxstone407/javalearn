package test4;

import java.util.Scanner;

public class CarTest {
    public static void main(String[] args) {
        Car[] arr =  new Car[3];
        Scanner sc =new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            Car car = new Car ();
            System.out.println("请输入汽车的品牌：");
            car.setBrand(sc.next());
            System.out.println("请输入汽车的价格：");
            car.setPrice(sc.nextDouble());
            System.out.println("请输入汽车的颜色");
            car.setColor(sc.next());
            arr[i] = car;
        }
        for (int i = 0; i < arr.length; i++) {
            Car car = arr[i];
            System.out.println(car.getBrand()+","+car.getPrice()+","+car.getColor());
        }
    }
}
