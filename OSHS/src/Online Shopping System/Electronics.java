package OSHS;

class Electronics extends Product{
	 private String powerSupply;
	 private String warrantyPeriod;
	public Electronics(String productId ,String name ,double Price,String brand,String powerSupply ,String warrantyPeriod ){
			super(productId,name, Price, brand );
		this.powerSupply= powerSupply;
		this.warrantyPeriod=warrantyPeriod;
		
		}
	public String getpowerSupply() {
		return powerSupply;
	}
	public void setpowerSupply (String powerSupply) {
		this.powerSupply = powerSupply;
}
	
	public String getwarrantyPeriod() {
		return warrantyPeriod;
	}
	public void setwarrantyPeriod (String warrantyPeriod) {
		this.warrantyPeriod = warrantyPeriod;
}
		public void displayDetails() {
			System.out.print("Product ID: "+getProductId() );
			System.out.print(" Name: "+getName() );
			System.out.print(" Price $: "+getPrice()+"$" );
			System.out.print(" Brand: "+getBrand() );
			System.out.print(" Power Supply: " +getpowerSupply() );
	        System.out.println(" Warranty Period: " + getwarrantyPeriod() );
		}
			
		
		public  double calculateDiscount() {
			double DiscountPercentage = 0.1;
			double ResultEquation =getPrice()-(getPrice()*DiscountPercentage);
			return ResultEquation;
		}
		
		
		
}