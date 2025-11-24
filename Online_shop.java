import java.util.ArrayList;
import java.util Scanner;

class Product {
    int id;
    String name;
    double price;
    public Product(int id, String name, double price) {
       this.id = id;
       this.name = name;
       this.price = price;
   }

@Override
   public String toString() {
       return "ID: " + id + " | Name: " + name + " | Price: $" + price;
   }
   
public class OnlineShop {
   	static ArrayList<Product> products=new ArrayList<>();
   	static Scanner scanner = new Scanner(System.in);
   	public static void main(String[] args) {
       // Tambahkan beberapa produk awal agar tidak kosong
       products.add(new Product(1, "Laptop", 1200.50));
       products.add(new Product(2, "Headphones", 150.0));
       products.add(new Product(3, "Keyboard", 75.25));
       boolean running = true;
       while (running) {
           System.out.println("\n=== Online Shop Terminal ===");
           System.out.println("1. Add Product");
           System.out.println("2. View Products");
           System.out.println("3. Update Product");
           System.out.println("4. Delete Product");
           System.out.println("5. Exit");
           System.out.print("Choose option: ");
           int choice = 0;
           try {
               String input = scanner.nextLine();
               if (input.isEmpty()) { // Untuk IDE yang otomatis timeout, pilih default
                   choice =2;//default: lihat produk
               } else {
                   choice = Integer.parseInt(input);
               }
           } catch (NumberFormatException e) {
               System.out.println("Invalid input! Please enter a number.");
               continue;
           }
           switch (choice) {
               case 1 -> addProduct();
               case 2 -> viewProducts();
               case 3 -> updateProduct();
               case 4 -> deleteProduct();
               case 5 -> {
                   System.out.println("Exiting...");
                   running = false;
               }
               default -> System.out.println("Invalid choice! Please select 1-5.");
           }
       }
   }
   
   private static void addProduct() {
    	   try {
           System.out.print("Enter product ID: ");
           int id = Integer.parseInt(scanner.nextLine());
           System.out.print("Enter product name: ");
           String name = scanner.nextLine();
           System.out.print("Enter product price: ");
           double price = Double.parseDouble(scanner.nextLine());
           products.add(new Product(id, name, price));
           System.out.println("Product added successfully!");
       } catch (NumberFormatException e) {
           System.out.println("Invalid input! Product not added.");
       }
   }
   
   private static void viewProducts() {
       if (products.isEmpty()) {
           System.out.println("No products found.");
       } else {
           System.out.println("\n--- Product List ---");
           for (Product product : products) {
               System.out.println(product);
           }
       }
   }
   
   private static void updateProduct() {
       System.out.print("Enter product ID to update: ");
       int id;
       try {
           id = Integer.parseInt(scanner.nextLine());
       } catch (NumberFormatException e) {
           System.out.println("Invalid ID!");
           return;
       }
       for (Product product : products) {
           if (product.id == id) {
                              System.out.print("Enter new name: ");
               product.name = scanner.nextLine();
               while (true) {
                   try {
                       System.out.print("Enter new price: ");
                       product.price = Double.parseDouble(scanner.nextLine());
                       break;
                   } catch (NumberFormatException e) {
                       System.out.println("Invalid price! Please enter a number.");
                   }
               }
               System.out.println("Product updated successfully!");
               return;
           }
       }
       System.out.println("Product not found!");
   }

private static void deleteProduct() {
       System.out.print("Enter product ID to delete: ");
       int id;
       try {
           id = Integer.parseInt(scanner.nextLine());
       } catch (NumberFormatException e) {
           System.out.println("Invalid ID!");
           return;
       }
       for (int i = 0; i < products.size(); i++) {
           if (products.get(i).id == id) {
               products.remove(i);
               System.out.println("Product deleted successfully!");
               return;
           }
       }
       System.out.println("Product not found!");
   }
}