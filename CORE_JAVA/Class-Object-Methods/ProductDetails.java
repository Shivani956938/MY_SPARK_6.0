class Product{
	String name ;
	double price;
	int quantity;
}

class ProductDetails 
{
	public static void main(String[] args) 
	{
		Product p = new Product();
		p.name = "Tshirst";
		p.price = 250;
		p.quantity = 2;
		double totalPrice = p.price * p.quantity;
		System.out.println("Prodduct name is : " + p.name);
		System.out.println("Prodduct price is : " + p.price);
		System.out.println("Prodduct quantity is : " + p.quantity);
		System.out.println("Prodduct total price is : " + totalPrice);
	}
}
