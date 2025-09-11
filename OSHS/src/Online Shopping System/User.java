package OSHS;


abstract class User {
	   private String name;
	   private String email;
	 
	   private String Password;
	    String cart;
	
	   
	   String adminId;
	    String adminName;
	    String adminEmail;
	        
	   abstract void addToCart();
	  abstract void removeFromCart();
	   abstract void checkout();
	   
	   
	   public User(String name,String email,String Password,String cart ) {
		   this.name=name;
		   this.email=email;
		   this.Password=Password;
		   this .cart=cart;
		   
		   
	   }
	   
	   public String getname() {
		   return name;
	   }
	   public String getPassword() {
		   return Password;
	   }
	   public String getemail() {
		   return email;
	   }
	
	 
	  
	  public String getcart() {
		  return cart;
	   }
	   public void setname(String name) {
		   this.name=name;
	   }
	   public void setPassword(String Password) {
		   this.Password=Password;
	   }
	   public void setemail(String email) {
		   this.email=email;
	   }
	   
	   
	   public void setcart(String cart) {
		  this.cart=cart;
	   } 
	   
	}