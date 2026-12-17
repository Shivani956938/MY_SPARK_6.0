class Product1{
	double price;
	int quantity;
	
	double calculateTotal(){
		double total = price * quantity;
		return total;
	}
}





class ProductService 
{
	public static void main(String[] args) 
	{
		Product1 p = new Product1();
		double price = p.price = 200;
		int quantity = p.quantity = 3;
		System.out.println("Price of 1 product : " + price);
		System.out.println("Quantity of product is : " + quantity);
		double total = p.calculateTotal();
		System.out.println("Total price is : " + total);
		 
	}
}
