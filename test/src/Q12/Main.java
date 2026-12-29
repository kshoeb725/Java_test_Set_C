package Q12;

class Product{
	static int productid =650;
	String name ="Apple";
	
	static void showInfo() {
		System.out.println(productid);
	}
	
	public  void displayInfo() {
		System.out.println("prdocutid"+productid);
		System.out.println("productName"+name);

	}
}

public class Main {
	public static void main(String[] args) {
		Product product = new Product();
		Product.showInfo();
		product.displayInfo();
	}

}
