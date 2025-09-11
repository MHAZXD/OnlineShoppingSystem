package OSHS;
import java.util.ArrayList;
import java.util.List;

class Customer extends User{
	private   String address;
	private String paymentMethod;
	 private List<Product> cart;
	public Customer(String name,String email,String Password,String cart,String address ) {
		super(Password,name,email, cart);
		
		 validateName(name);
	     validateEmail(email);
	     validatePassword(Password);
	     validateAddress(address);
	     this.cart = new ArrayList<>(); 
	}
	
	
	public String getaddress() {
        return address;
	}
	public String getpaymentMethod() {
		return paymentMethod;
	}
	 public void setaddress(String address) {
		  this.address=address;
	   }
	 public void setpaymentMethod(String paymentMethod) {
		 this.paymentMethod=paymentMethod;
		
	 }
	
	 public void removeFromCart() {
	        System.out.println("Item removed from cart.");
	    }
	 void checkout() {
	System.out.println("Checkout completed for customer " + getname());
	 }

	

 private void validateName(String name) {
     if (name.isEmpty()) {
         throw new IllegalArgumentException("Name cannot be empty.");
     }
 }

 private void validateEmail(String email) {
     if (!email.contains("@")) {
         throw new IllegalArgumentException("Invalid email format.");
     }
 }

 private void validatePassword(String password) {
     if (password.length() < 8) {
         throw new IllegalArgumentException("Password must be at least 8 characters long.");
     }
 }
 private void validateAddress(String address) {
     if (address == null) {
         throw new IllegalArgumentException("Address cannot contain a PO Box");
     }
     if (address.isEmpty()) {
         throw new IllegalArgumentException("Address cannot be empty");
     }
     
     this.address = address;
 }


 
 public void displayDetails() {
 	System.out.println("emai: "+getemail() );
			System.out.println("Name: "+getname() );
			System.out.println("Password: "+getPassword() );
			System.out.println("Address: "+getaddress() );
			
}
 public void addToCart(Product product) {
	    cart.add(product);
	    System.out.println(product.getName() + " added to the cart.");
	}



@Override
void addToCart( ) {

	
}

}



