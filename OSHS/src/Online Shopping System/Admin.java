package OSHS;

class Admin extends User {
    private String role;
    private static String permissions;
   
    public Admin(String name,String email,String Password) {
        super(name, email,Password, permissions);
       
   }
    
    String  adminName;
    String adminEmail;
    String adminpas;
    
    public Admin(String name,String email,String Password, String adminName,String cart, String adminEmail, String adminpas) {
    	super(name, email,cart,Password);
		this.adminName=adminName;
		this.adminEmail=adminEmail;
		this.adminpas=adminpas;
    }

	public String getadminpas() {
        return adminId;
    }

    public void setadminpas(String adminId) {
        this.adminId = adminId;
    }

    public String getadminName() {
        return adminName;
    }

    public void setadminName(String adminName) {
        this.adminName = adminName;
    }

    public String getadminEmail() {
        return adminEmail;
    }

    public void setadminEmail(String adminEmail) {
        this.adminEmail = adminEmail;
    }
   
    
       
        public String getrole(){
	 		   return role;
	 	   }
        
        public void setrole(String role) {
	        this.role = role;
    }
       
        public void displayDetails() {
	    	System.out.println("Admin Name: "+getname() );
			System.out.println("Admin Email: "+getemail() );
			System.out.println("Admin Password : "+getPassword() );
			
	    }

    void addToCart() {
        System.out.println("Admin cannot add items to cart.");
    }
    
    public void removeFromCart() {
        System.out.println("Admin cannot remove items from cart.");
    }

    void checkout() {
        System.out.println("Checkout completed for admin " + getname());
    }
}


