import java.util.*;

public class RestaurantApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] menuItems = {
                "Pizza",
                "Burger",
                "Pasta",
                "Sandwich",
                "Coffee"
        };

        int[] prices = {250, 150, 200, 120, 80};
        int[] cart = new int[menuItems.length];

        int choice;

        do {
            System.out.println("\n===== RESTAURANT MENU =====");

            for (int i = 0; i < menuItems.length; i++) {
                System.out.println((i + 1) + ". " + menuItems[i] + " - ₹" + prices[i]);
            }

            System.out.println("6. View Cart");
            System.out.println("7. Checkout");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 5) {

                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                cart[choice - 1] += qty;

                System.out.println(menuItems[choice - 1] + " added to cart!");

            }

            else if (choice == 6) {

                System.out.println("\n===== YOUR CART =====");

                int total = 0;

                for (int i = 0; i < menuItems.length; i++) {

                    if (cart[i] > 0) {

                        int itemTotal = cart[i] * prices[i];
                        total += itemTotal;

                        System.out.println(menuItems[i] +
                                " x " + cart[i] +
                                " = ₹" + itemTotal);
                    }
                }

                System.out.println("Total: ₹" + total);
            }

            else if (choice == 7) {

                int total = 0;

                System.out.println("\n===== BILL =====");

                for (int i = 0; i < menuItems.length; i++) {

                    if (cart[i] > 0) {

                        int itemTotal = cart[i] * prices[i];
                        total += itemTotal;

                        System.out.println(menuItems[i] +
                                " x " + cart[i] +
                                " = ₹" + itemTotal);
                    }
                }

                System.out.println("Total Amount: ₹" + total);
                System.out.println("Thank you for ordering!");

            }

        } while (choice != 8);

        System.out.println("Exiting Restaurant System...");
        sc.close();
    }
}