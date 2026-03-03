package a03staticdemo3;

import java.util.ArrayList;

public class StudentUtil {
    private StudentUtil() {}
    public static int getMaxAge(ArrayList<Student> students) {
        int maxAge = 0;
        for (int i = 0; i < students.size(); i++) {
            int age = students.get(i).getAge();
            if(age > maxAge){
                maxAge = age;
            }
        }
        return maxAge;
    }
}
