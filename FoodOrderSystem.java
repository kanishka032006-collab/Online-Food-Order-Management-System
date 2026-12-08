import java.util.Scanner;

public class FoodOrderSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Food food = null;

        System.out.println("===== ONLINE FOOD ORDER SYSTEM =====");

        System.out.println("1. Pizza - Rs.250");
        System.out.println("2. Burger - Rs.120");

        System.out.print("Select Food: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                food = new Pizza("Cheese Pizza", 250);
                break;

            case 2:
                food = new Burger("Veg Burger", 120);
                break;

            default:
                System.out.println("Invalid Food Selection!");
                sc.close();
                return;
        }

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (quantity > 0) {

            food.displayDetails();

            System.out.println("Quantity: " + quantity);

            double total = food.calculatePrice(quantity);

            System.out.println("Total Price: Rs." + total);

            double discountPrice =
                    food.calculatePrice(quantity, 10);

            System.out.println("Price After 10% Discount: Rs."
                    + discountPrice);

            System.out.println("\nOrder Placed Successfully!");

        } else {

            System.out.println("Invalid Quantity!");
        }

        sc.close();
    }
}