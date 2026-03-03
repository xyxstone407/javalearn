package a03staticdemo3;

import java.util.ArrayList;

public class test1 {
    static void main() {
        ArrayList<Student> students = new ArrayList<>();
        Student s1 = new Student("zhangsan",18,"man");
        Student s2 = new Student("lisi",19,"man");
        Student s3 = new Student("wangwu",20,"woman");
        students.add(s1);
        students.add(s2);
        students.add(s3);
        int maxAge =  StudentUtil.getMaxAge(students);
        System.out.println("最大年龄是：" + maxAge);
    }
}
