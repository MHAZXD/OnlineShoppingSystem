package OSHS;

public abstract class Product {
	private String productId;
	private String name;
	private double price;
	private String brand;
	public Product (String productId ,String name ,double Price,String brand  )   {
	this.productId = productId;
	this.name=name;
	this.price =Price;
	this.brand= brand;
	}
	
	public abstract void displayDetails();
	public abstract double calculateDiscount();
	
	
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId=productId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name =name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double Price) {
		this.price = Price;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand (String brand) {
		this.brand = brand;
}
	public static Product[] values() {
		
		return null;
	}
	
	public void addToCart(Product product) {
		// TODO Auto-generated method stub
		
	}
    }


     





		
		    


	
	 

	
	



