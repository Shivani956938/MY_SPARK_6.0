public class ProductDetails {
    public static void main(String[] args) {
        Product p1 = new Product("Shivani",20, 2);
        Product p2 = new Product("Rani",30, 3);
        Product p3 = new Product("Kiran",40, 4);

        p1.showBill();

        p2.showBill();

        p3.showBill();

    }
}
