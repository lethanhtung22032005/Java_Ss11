package COFFEESHOP;

public class Coffee extends Drink{
    private boolean hasMilk;
    public Coffee(int id, String name, double price, boolean hasMilk){
        super(name, price, id);
        this.hasMilk = hasMilk;
    }
    @Override
    public double calculatePrice(){
        if (hasMilk == true) {
            price = price + 5000;
        }
        return price;
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        if (hasMilk == true) {
            System.out.println(" | Có sữa");
        }else {
            System.out.println(" | Đen đá");
        }
    }
}
