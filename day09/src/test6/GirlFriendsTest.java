package test6;

public class GirlFriendsTest {
    public static void main(String[] args) {
        GirlFriends gf1 = new GirlFriends("小红", 18, '女', "看书");
        GirlFriends gf2 = new GirlFriends("小绿", 19, '女', "打游戏");
        GirlFriends gf3 = new GirlFriends("小黄", 20, '女', "跑步");
        GirlFriends gf4 = new GirlFriends("小紫", 215, '女', "旅行");
        GirlFriends[] arr = new GirlFriends[4];
        arr[0] = gf1;
        arr[1] = gf2;
        arr[2] = gf3;
        arr[3] = gf4;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            GirlFriends gf = arr[i];
            sum += gf.getAge();
        }
        int avg = sum / arr.length;
        System.out.println(avg);
        int count = 0;
        for (int j = 0; j < arr.length; j++) {
            GirlFriends gf = arr[j];
            if (gf.getAge() < avg) {
                count++;
                gf.showInformation();
            }
        }
        System.out.println(count);

    }
}
