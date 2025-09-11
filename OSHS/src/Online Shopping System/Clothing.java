package OSHS;

class Clothing extends Product {
    private String size;
    private String color;

    public Clothing(String productId, String name, double price, String brand, String size, String color) {
        super(productId, name, price, brand);
        this.size = size;
        this.color = color;
    }
    
    public String getsize() {
		return size;
	}
    public void setsize (String size) {
		this.size = size;
}
    
    public String getcolor() {
		return color;
	}
    
    public void setcolor (String color) {
		this.color = color;
}

    public void displayDetails() {
    	System.out.print("Product ID: "+getProductId() );
		System.out.print(" Name: "+getName() );
		System.out.print(" Price $: "+getPrice()+"$" );
		System.out.print(" Brand: "+getBrand() );
        System.out.print(" Size: " + getsize());
        System.out.println(" Color: " + getcolor() );
    }
	public  double calculateDiscount() {
		double DiscountPercentage = 0.1;
		double ResultEquation =getPrice()-(getPrice()*DiscountPercentage);
		return ResultEquation;
		
	}
	
	}

