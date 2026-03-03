public class company {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.setName("张三");
        manager.setId("123");
        manager.setSalary(15000);
        manager.setBonus(6000);
        manager.work();



        Coder coder = new Coder();
        coder.setName("李四");
        coder.setId("135");
        coder.setSalary(10000);
        coder.work();
    }
}