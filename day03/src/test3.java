public class test3 {
    public static void main(String[] args) {
        int x =10;
        int y =x++;
        int z=++x;
        System.out.println("x="+x);//12
        System.out.println("y="+y);//10
        System.out.println("z="+z);//12
    }
}
