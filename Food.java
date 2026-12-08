class Food {

    String foodName;
    double price;

    Food(String foodName, double price) {
        this.foodName = foodName;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Food Name: " + foodName);
        System.out.println("Price: Rs." + price);
    }

    // Method Overloading
    double calculatePrice(int quantity) {
        return price * quantity;
    }

    double calculatePrice(int quantity, double discount) {
        double total = price * quantity;
        return total - (total * discount / 100);
    }
}

// Inheritance
class Pizza extends Food {

    Pizza(String name, double price) {
        super(name, price);
    }

    // Method Overriding
    @Override
    void displayDetails() {
        System.out.println("Food Category: Pizza");
        super.displayDetails();
    }
}

// Inheritance
class Burger extends Food {

    Burger(String name, double price) {
        super(name, price);
    }

    // Method Overriding
    @Override
    void displayDetails() {
        System.out.println("Food Category: Burger");
        super.displayDetails();
    }
}