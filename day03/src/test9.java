import java.awt.print.Printable;
import java.util.Scanner;

public class test9 {
    public static void main(String[] args) {
        int firstHeight=150;
        int secondHeight=165;
        int thirdHeight=210;
        int higer = (firstHeight>secondHeight? firstHeight: secondHeight);
        int highest = (higer>thirdHeight?higer:thirdHeight);
        System.out.print(highest);



    }
}
