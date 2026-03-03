void main() {
    Scanner input = new Scanner(System.in);
    IO.print("请输入一个整数：");
    int number1 = input.nextInt();
    IO.print("请输入另一个整数：");
    int number2 = input.nextInt();
    boolean result = number1 == 6 || number2 == 6 || (number1 + number2) % 6 == 0;
    IO.println(result);
    Scanner input2 = new Scanner(System.in);
    //输入一个整数
    IO.print("请输入一个整数：");
    int number = input2.nextInt();
    //判断是否是奇数
    boolean isOdd = number % 2 != 0;
    IO.println("是否是奇数：" + isOdd);
    int a = 10;
    int b = a++;
    IO.println(b);

}
