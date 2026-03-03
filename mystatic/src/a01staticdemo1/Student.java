package a01staticdemo1;

public class Student {
    private String name;
    private int age;
    static String teacher;

    public Student() {
    }

    public Student(String name, int age, String teacher) {
        this.name = name;
        this.age = age;
        this.teacher = teacher;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }
    public void show(){
        System.out.println("name:"+name+",age:"+age+",teacher:"+teacher);
    }
    public void study(){
        System.out.println(name+" is studying");
    }
}
