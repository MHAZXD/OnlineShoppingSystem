package OSHS;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    static double total = 0;
    static List<Double> cart = new ArrayList<>();
    static Electronics electronicsP1;
    static Electronics electronicsP2;
    static Electronics electronicsP3;
    static Clothing ClothingP01;
    static Clothing ClothingP02;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to our website\r\n" + "Choose the number that suits you 1-Admin 2-Customer ");
        int choice = scanner.nextInt();
        scanner.nextLine(); 

        if (choice == 1) { // Admin
            System.out.println("Enter the Password: ");
            int password = scanner.nextInt();
            if (password == 12345678) {
                Admin admin = new Admin("Mohammed", "m@gmail.com", "12345678");
                admin.displayDetails();
                admin.addToCart();
                admin.removeFromCart();
                admin.checkout();
                System.exit(0);
            } else {
                System.out.println("Incorrect Password. Exiting...");
                System.exit(0);
            }
        } else if (choice == 2) { // Customer
            List<Customer> customers = new ArrayList<>();

            while (true) {
                try {
                    System.out.print("Your Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Your Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Your Password: ");
                    String password = scanner.nextLine();

                    System.out.print("Your Address: ");
                    String address = scanner.nextLine();

                    Customer customer = new Customer(name, email, password, address, address);
                    customers.add(customer);

                    System.out.println("Customer Details:");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                    System.out.println("Please try again.");
                }

                for (Customer customer : customers) {
                    System.out.println("----------------------");
                    customer.displayDetails();
                }

                System.out.println("Press 1 to exit or Press Enter to Add another customer");
                String Continue = scanner.nextLine();
                if (Continue.equalsIgnoreCase("1")) {
                    break;
                }
            }
        }

        // Display products
        
      System.out.println("The Products:");
        
    	  electronicsP1 = new Electronics("102", "SmartTV", 299.99, "Sony", "110V", "24Month");
    	 electronicsP1.displayDetails();
    	 System.out.println("Discounted Price: " + electronicsP1.calculateDiscount());

          electronicsP2 = new Electronics("100", "TV", 499.99, "Samsung", "110V", "24Month");
         electronicsP2.displayDetails();
    	 System.out.println("Discounted Price: " + electronicsP2.calculateDiscount());

          electronicsP3 = new Electronics("101", "USB Cable", 14.99, "ANKER", "30W", "12Month");
         electronicsP3.displayDetails();
    	 System.out.println("Discounted Price: " + electronicsP3.calculateDiscount());
    	
         
         
          ClothingP01= new Clothing("C124","T-shirt",59.99,"Nike","Medium( M )","Black");
         ClothingP01.displayDetails();
    	 System.out.println("Discounted Price: " + ClothingP01.calculateDiscount());
    	 ClothingP02= new Clothing("C434","Jacket",119.99,"Adidas","Large( L )","Brown");
         ClothingP02.displayDetails();
    	 System.out.println("Discounted Price: " + ClothingP02.calculateDiscount());

        // Handle product selection and calculate total
        while (true) {
            System.out.println("Enter the product Name to add to your cart (or 'done' to finish):");
            String choiceProduct = scanner.nextLine().toLowerCase();

            switch (choiceProduct) {
                case "smarttv":
                    addToCart(new Electronics("102", "SmartTV", 299.99, "Sony", "110V", "24Month"));
                    System.out.println("SmartTV added to the cart,SmartTV price after discount:"+electronicsP1.calculateDiscount());
                    break;
                case "tv":
                    addToCart(new Electronics("100", "TV",  499.99, "Samsung", "110V", "24Month"));
                    System.out.println("TV added to the cart,TV price after discount:"+electronicsP2.calculateDiscount());
                    break;
                case "usb cable":
                    addToCart(new Electronics("101", "USB Cable", 14.99, "ANKER", "30W", "12Month"));
                    System.out.println("USB Cable added to the cart,USB Cable price after discount:"+electronicsP3.calculateDiscount());
                    break;
                case "t-shirt":
                    addToCart(new Clothing("C124", "T-shirt", 59.99, "Nike", "Medium( M )", "Black"));
                    System.out.println("T-shirt added to the cart,shirt price after discount:"+ ClothingP01.calculateDiscount());
                    break;
                case "jacket":
                    addToCart(new Clothing("C434", "Jacket", 119.99, "Adidas", "Large( L )", "Brown"));
                    System.out.println("Jacket added to the cart,Jacket price after discount: "+ ClothingP02.calculateDiscount());
                    break;
                case "done":
                    if (!cart.isEmpty()) {
                        double totalPrice = cart.stream().mapToDouble(Double::doubleValue).sum();
                        System.out.println("Total Price in Cart: $" + totalPrice);
                    } else {
                        System.out.println("Your cart is empty.");
                    }
                    System.out.println("Thank you for shopping!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a valid product name.");
                    break;
            }
        }
        
    }

	private static void addToCart(Clothing clothing) {
		
		 cart.add(clothing.calculateDiscount());
	}

	private static void addToCart(Electronics electronics) {
		
		 cart.add(electronics.calculateDiscount());
	}

	
}

   
