import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    static void main() {
        ArrayList<Student> list = new ArrayList<>();
        loop:
        while (true) {
            System.out.println("------------------欢迎来到学生管理系统-----------------");
            System.out.println("1:添加学生");
            System.out.println("2:删除学生");
            System.out.println("3:修改学生");
            System.out.println("4:查询学生");
            System.out.println("5:退出");
            System.out.println("请输入您的选择：");
            Scanner sc = new Scanner(System.in);
            String choose = sc.next();
            switch (choose) {
                case "1" -> addStudent(list);
                case "2" -> deleteStudent(list);
                case "3" -> updateStudent(list);
                case "4" -> queryStudent(list);
                case "5" -> {
                    System.out.println("退出");
                    break loop;
                }
                default -> System.out.println("输入错误，请重新输入");
            }

        }
    }
   //添加学生
    public static void addStudent(ArrayList<Student> list){
        Student s = new Student();
        Scanner sc = new Scanner(System.in);
        String id ;
        while (true) {
            System.out.println("请输入学生的id");
            sc = new Scanner(System.in);
            id = sc.next();
            //判断id是否存在
            boolean flag = contains(list,id);
            if (flag){
                System.out.println("该id重复，请重新输入");
            }else{
                break;
            }
        }
        s.setId(id);
        System.out.println("请输入学生的姓名");
        String name = sc.next();
        s.setName(name);
        System.out.println("请输入学生的年龄");
        int age = sc.nextInt();
        s.setAge(age);
        System.out.println("请输入学生的家庭住址");
        String address = sc.next();
        s.setAddress(address);
        list.add(s);

    }
    //判断学生的id是否唯一
    public static boolean contains(ArrayList<Student> list,String id){
       /* for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)){
                return true;
            }
        }
        return false; */
        return getIndex(list,id) >= 0;
    }
    //得到学生在集合中的索引
    public static int getIndex(ArrayList<Student> list,String id){
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getId().equals(id)){
                return i ;
            }
        }
        return -1;
    }
    // 删除学生
    public static void deleteStudent(ArrayList<Student> list){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要删除的学生id");
        String id = sc.next();
        int index = getIndex(list,id);
        if(index >= 0){
            list.remove(index);
            System.out.println("删除成功");
        }else{
            System.out.println("id不存在，删除失败");
        }
    }
    // 修改学生
    public static void updateStudent(ArrayList<Student> list){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要修改的学生id");
        String id = sc.next();
        int index = getIndex(list,id);
        if(index < 0 ){
            System.out.println("id不存在，修改失败");
        }else{
            Student stu = list.get(index);
            System.out.println("请输入学生的新id");
            String newId = sc.next();
            stu.setId(newId);
            System.out.println("请输入学生的新姓名");
            String newName =sc.next();
            stu.setName(newName);
            System.out.println("请输入学生的新年龄");
            int newAge = sc.nextInt();
            stu.setAge(newAge);
            System.out.println("请输入学生的新家庭住址");
            String newAddress = sc.next();
            stu.setAddress(newAddress);
            System.out.println("修改成功");
        }
    }
    // 查询学生
    public static void queryStudent(ArrayList<Student> list) {
        if (list.size() == 0 ){
            System.out.println("当前无学生信息，请添加后再查询");
        }else{
            System.out.println("id\t\t姓名\t年龄\t家庭住址");
            for (int i = 0; i < list.size(); i++) {
                Student student  = list.get(i);
                System.out.println(student.getId() + "\t" + student.getName() + "\t" + student.getAge() + "\t" + student.getAddress());
            }
        }
    }
}

