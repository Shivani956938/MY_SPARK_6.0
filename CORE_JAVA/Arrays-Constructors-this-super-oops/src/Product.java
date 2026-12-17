public class Product {
    String name;
    double price;
    int quantity;
    Product(String name, double price, int quantity){
        this.name=name;
        this.price=price;
        this.quantity=quantity;
    }
    public double calculateTotal(){
        double totalprice = price * quantity;
        return totalprice;
    }
    public void showBill(){
        System.out.println("Name:" + name);
        System.out.println("Price:" + price);
        System.out.println("Quantity:"+ quantity);
        System.out.println("Total Price:" + calculateTotal());
    }
}
