import java.util.Scanner;
public class Store1 {


    static String[] products = {"T-Shirt", "Jeans", "Shoes", "Jacket"};
    static double[] prices = {500, 1200, 2000, 2500};

    static String[] cart = new String[10];
    static int cartCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Management m = new Management();
        int choice;


        do {
            System.out.println("\n===== MYNTRA CLONE =====");
            System.out.println("1. View Products");
            System.out.println("2. Search Product");
            System.out.println("3. Add to Cart");
            System.out.println("4. Delete from Cart");
            System.out.println("5. View Bill");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    m.viewProducts();
                    break;
                case 2:
                    searchProduct();
                    break;
                case 3:
                    addToCart();
                    break;
                case 4:
                    deleteFromCart();
                    break;
                case 5:
                    generateBill();
                    break;
                case 6:
                    System.out.println("Thank you for shopping!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    class Managment {
        Scanner sc = new Scanner(System.in);

        static void viewProducts() {
            System.out.println("\nAvailable Products:");
            for (int i = 0; i < products.length; i++) {
                System.out.println((i + 1) + ". " + products[i] + " - Rs." + prices[i]);
            }
        }

        static void searchProduct() {
            System.out.print("Enter product name to search: ");
            String search = sc.next();

            boolean flag = false;
            for (int i = 0; i < products.length; i++) {
                if (products[i].equalsIgnoreCase(search)) {
                    System.out.println("Product found: " + products[i] + " - Rs." + prices[i]);
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                System.out.println("Product not found!");
            }
        }

        static void addToCart() {
            viewProducts();
            System.out.print("Enter product number to add to cart: ");
            int num = sc.nextInt();

            if (num > 0 && num <= products.length) {
                cart[cartCount] = products[num - 1];
                cartCount++;
                System.out.println("Product added to cart!");
            } else {
                System.out.println("Invalid product number!");
            }
        }

        static void deleteFromCart() {
            if (cartCount == 0) {
                System.out.println("Cart is empty!");
                return;
            }

            System.out.println("Cart Items:");
            for (int i = 0; i < cartCount; i++) {
                System.out.println((i + 1) + ". " + cart[i]);
            }

            System.out.print("Enter item number to delete: ");
            int del = sc.nextInt();

            if (del > 0 && del <= cartCount) {
                for (int i = del - 1; i < cartCount - 1; i++) {
                    cart[i] = cart[i + 1];
                }
                cartCount--;
                System.out.println("Item removed from cart!");
            } else {
                System.out.println("Invalid choice!");
            }
        }

        static void generateBill() {
            if (cartCount == 0) {
                System.out.println("Cart is empty!");
                return;
            }

            int total = 0;
            System.out.println("\n===== BILL =====");
            for (int i = 0; i < cartCount; i++) {
                for (int j = 0; j < products.length; j++) {
                    if (cart[i].equals(products[j])) {
                        System.out.println(cart[i] + " - Rs." + prices[j]);
                        total += prices[j];
                    }
                }
            }
            System.out.println("Total Amount: Rs." + total);
        }
    }

}