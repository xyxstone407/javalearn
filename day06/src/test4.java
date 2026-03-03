public class test4 {
    public static void main(String[] args) {
        double area1 = compare(44.3,33.4);
        double area2 = compare(54.3,25.7);
        System.out.print(area1>area2?"area1":"area2");

    }
    public static double compare(double len,double width){
        double area = len*width;
        return area;
    }
}
