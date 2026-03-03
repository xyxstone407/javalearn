package test;

import java.util.ArrayList;

public class test6 {
    static void main() {
        ArrayList<Phone> list = new ArrayList<>();
        Phone p1 = new Phone("Apple", 8000);
        Phone p2 = new Phone("Huawei", 2999);
        Phone p3 = new Phone("Xiaomi", 1000);
        list.add(p1);
        list.add(p2);
        list.add(p3);
        ArrayList<Phone> list1 = result(list);
        if(list1.size() > 0 ){
            for (int i = 0; i < list1.size(); i++) {
                System.out.println(list1.get(i).getBrand() + "," + list1.get(i).getPrice());

            }
        }else{
            System.out.println("没有价格小于3000的手机");
        }

    }
    public static ArrayList<Phone> result(ArrayList<Phone> list){
        ArrayList<Phone> list1 = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getPrice() < 3000){
                list1.add(list.get(i));
            }
        }
        return list1;

    }
}
