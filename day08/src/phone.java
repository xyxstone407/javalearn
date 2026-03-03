public class phone {
    private String brand;
    private double price;
    private String color;

    public phone() {
    }

    public phone(String brand, double price, String color) {
        this.brand = brand;
        this.price = price;
        this.color = color;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand(String brand) {
        return brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;

    }
    public void call(){
        System.out.println("正在使用价格为" + price + "元的"+color +brand+"手机打电话");
    }
    public void sendMessage(){
        System.out.println("正在使用价格为" + price + "元的"+color +brand+"手机发短信");
    }
}
