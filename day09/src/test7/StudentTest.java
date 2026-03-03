package test7;


import java.awt.*;

public class StudentTest {
    public static void main(String[] args) {
        Student student1 = new Student(1, "张三", 18);
        Student student2 = new Student(2, "李四", 19);
        Student student3 = new Student(3, "王五", 20);
        //创建数组，存储学生信息
        Student[] arr = new Student[3];
        arr[0] = student1;
        arr[1] = student2;
        arr[2] = student3;
        //删除学生id
        int index = getIndex(arr,2);
        if(index>=0){
            arr[index] = null;
            printArr(arr);
        }else{
            System.out.println("当前id不存在，请重新输入");
        }
        //添加新的学生对象
        Student student4 = new Student(1, "马六", 21);
        //进行唯一性判断
        boolean flag = contains(arr, student4.getId());
        int count = getCount(arr);
        if (flag) {
            System.out.println("当前id重复，请修改id后再重新添加");
        } else {

            if (count == arr.length) {
                Student[] newARR = creatNewArr(arr);
                newARR[count] = student4;
                printArr(newARR);

            } else {
                arr[count] = student4;
                printArr(arr);
            }
        }


    }

    //判断新的id是否和原有的id重复的方法
    public static boolean contains(Student[] arr, int id) {
        for (int i = 0; i < arr.length; i++) {
            Student student = arr[i];
            if (student.getId() == id) {
                return true;
            }
        }
        return false;
    }

    //找出原本数组中第几个为null
    public static int getCount(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                count++;
            }
        }
        return count;
    }


    //打印最后的数组信息
    public static void printArr(Student[] arr) {
        for (int i = 0; i < arr.length; i++) {
            Student stu = arr[i];
            if (stu != null) {
                System.out.println(stu.getId() + "," + stu.getName() + "," + stu.getAge());
            }


        }
    }

    //若原本的数组已满，创造一个新的数组
    public static Student[] creatNewArr(Student[] arr) {
        Student[] newARR = new Student[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            newARR[i] = arr[i];
        }
        newARR[arr.length] = null;
        return newARR;
    }

    public static int getIndex(Student[] arr, int id) {
        for (int i = 0; i < arr.length; i++) {
            Student stu = arr[i];
            if (arr[i] != null) {
                int sid = stu.getId();
                if (sid == id) {
                    return i;
                }

            }
        }return-1;
    }
}
