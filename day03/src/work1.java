public class work1 {
    public static void main(String[] args) {
        int fatherHeight = 177;
        int motherHeight = 165;
        double sonHeight = (fatherHeight + motherHeight)*1.08/2;
        double daughterHeight = (fatherHeight*0.923 + motherHeight)/2;
        System.out.print("儿子的预计身高为："+sonHeight);
        System.out.print("女儿的预计身高为："+daughterHeight);

    }
}
