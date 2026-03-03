public class Pet {
    public static void  main(String[] args) {
        Cat cat1 = new Cat();
        Dog dog1 = new Dog();
        cat1.setColor("花色");
        cat1.setBreed("波斯猫");
        dog1.setColor("黑色");
        dog1.setBreed("藏獒");
        cat1.eat();
        cat1.catchMouse();
        dog1.eat();
        dog1.lookHome();

    }
}
