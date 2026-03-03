package test7;

import static test7.StudentTest.getIndex;

public class test3 {
    public static void main(String[] args) {
        Student student1 = new Student(1, "张三", 18);
        Student student2 = new Student(2, "李四", 19);
        Student student3 = new Student(3, "王五", 20);
        Student[] arr = new Student[3];
        arr[0] = student1;
        arr[1] = student2;
        arr[2] = student3;
        int index = getIndex(arr,2);
        if(index>=0){
            Student student = arr[index];
            student.setAge(student.getAge()+1);
           printArr(arr);
        }else{
            System.out.println("id不存在");
        }
    }

    public static int gerIndex(Student [] arr,int id){
        for (int i = 0; i < arr.length; i++) {
            Student stu =arr[i];
            if(stu!= null){
                int sid = stu.getId();
                if(sid == id){
                    return i;
                }
            }
        }return -1;
    }

    public static void printArr(Student[] arr) {
        for (int i = 0; i < arr.length; i++) {
            Student stu = arr[i];
            if (stu != null) {
                System.out.println(stu.getId() + "," + stu.getName() + "," + stu.getAge());
            }


        }
    }
}
