package test7;

public class test2 {
    public static void main(String[] args) {
        Student student1 = new Student(1, "张三", 18);
        Student student2 = new Student(2, "李四", 19);
        Student student3 = new Student(3, "王五", 20);
        Student[] arr = new Student[3];
        arr[0] = student1;
        arr[1] = student2;
        arr[2] = student3;
        int index = gerIndex(arr,2);;
        if(index>=0){
            arr[index] = null;
            for (int i = 0; i < arr.length; i++) {
                Student stu = arr[i];
                if(stu!=null) {
                    System.out.println(stu.getId() + "," + stu.getName() + "," + stu.getAge());
                }
            }
        }else{
            System.out.println("您输入的id不存在，请重新输入：");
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
}
