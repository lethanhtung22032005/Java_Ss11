package COFFEESHOP;

public abstract class Drink {
    protected String name;
    protected double price;
    protected int id;

    public Drink(String name, double price, int id) {
        this.name = name;
        this.price = price;
        this.id = id;
    }

    public abstract double calculatePrice();
    public void displayInfo() {
        System.out.println("Mã đồ uống:" + id +"|Tên đồ uống:" +name+"|Giá đồ uống:"+price  );
    };
}
