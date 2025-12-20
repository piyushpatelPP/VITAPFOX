package vitapfox;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Food class represents a single food item
public class Food {
    private String name;
    private int price;

    public Food(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}

// FoodMenu class manages the list of food items
class FoodMenu {
    private List<Food> foodItems;

    public FoodMenu() {
        this.foodItems = new ArrayList<>();
    }

    public void addFoodItem(String name, int price) {
        foodItems.add(new Food(name, price));
    }

    public void displayMenuWithinBudget(int budget) {
        System.out.println("Food items within budget Rs." + budget + ":");
        boolean found = false;
        for (Food item : foodItems) {
            if (item.getPrice() <= budget) {
                System.out.println(item.getName() + " - Rs." + item.getPrice());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No food items available within this budget.");
        }
    }

    // Method to add Shakers & Movers menu items
    public void addShakersMoversMenu() {
        addFoodItem("Only Oreo", 99);
        addFoodItem("Chocochip Oreo", 99);
        addFoodItem("Choco Oreo", 99);
        addFoodItem("Kitkat Oreo", 99);
        addFoodItem("KitKat", 109);
        addFoodItem("Oreo", 109);
        addFoodItem("Cookie & Cream", 109);
        addFoodItem("Triple Choco Chip", 109);
        addFoodItem("Mango Madness", 79);
        addFoodItem("Banana Blast", 79);
        addFoodItem("Blackcurrant", 79);
        addFoodItem("Kitkat", 119);
        addFoodItem("Oreo", 119);
        addFoodItem("Cookie & Cream", 119);
        addFoodItem("Mango Madness", 119);
        addFoodItem("StrawBerry", 119);
        addFoodItem("Brownie Nutella", 139);
        addFoodItem("Brownie Choco", 139);
        addFoodItem("Brownie Oreo", 139);
        addFoodItem("Brownie Choco chip", 139);
        addFoodItem("Nutella Chocolate Blast", 129);
        addFoodItem("Nutella Cookie & Cream", 129);
        addFoodItem("Nutella Brownie", 129);
        addFoodItem("Nutella Choco chip", 129);
        addFoodItem("Belgium Chocolate", 139);
        addFoodItem("Ferrero Rocher", 139);
        addFoodItem("Nutella Brownie", 139);
        addFoodItem("Protein Shake", 129);


        // Cool Crushes
        addFoodItem("Himalayan Phalsa", 39);
        addFoodItem("Indian Orange", 39);
        addFoodItem("Citrus Lemon", 39);
        addFoodItem("Blackcurrant", 39);
        addFoodItem("Blueberry", 39);
        addFoodItem("Strawberry", 39);
        addFoodItem("Alphonso Mango", 39);
        addFoodItem("Tropical Pineapple", 39);

// Milkshake Bites
        addFoodItem("Blackcurrant", 29);
        addFoodItem("Mango", 29);
        addFoodItem("Strawberry", 29);
        addFoodItem("Kit Kat", 29);
        addFoodItem("Oreo", 29);

// Banana-Based Shakes
        addFoodItem("Kitkat Banana", 89);
        addFoodItem("Oreo Banana", 89);
        addFoodItem("Chocochip Banana", 89);
        addFoodItem("Caramel Banana", 89);
        addFoodItem("Nutella Banana", 89);

// Mojitos
        addFoodItem("Brahmachari (Virgin Mojito)", 89);
        addFoodItem("Spice it Up (Masala Lemonade)", 89);
        addFoodItem("Monkey’s Favorite (Mango)", 89);
        addFoodItem("Chill Bro (Green Apple)", 89);
        addFoodItem("Tarzan (Blue Curacao)", 89);
        addFoodItem("Goosebumps Guaranteed (Blueberry)", 89);
        addFoodItem("Black Magic (Blackcurrant)", 89);
        addFoodItem("Bloody Mary (Watermelon)", 89);


    }

    // Method to add Olive menu items
    public void addOliveMenu() {
        addFoodItem("Rava Dosa", 60);
        addFoodItem("Onion Rava Dosa", 70);
        addFoodItem("Plain Dosa", 40);
        addFoodItem("Masala Dosa", 55);
        addFoodItem("Onion Dosa", 50);
        addFoodItem("Paneer Rava Masala Dosa", 85);
        addFoodItem("Onion Masala Dosa", 65);
        addFoodItem("Ragi Dosa", 70);
        addFoodItem("Pesarattu (Pesara Dosa)", 110);
        addFoodItem("Onion Pesarattu", 140);
        addFoodItem("Pizza Dosa", 140);
        addFoodItem("Butter Masala Dosa", 110);
        addFoodItem("Butter Cheese Dosa", 110);
        addFoodItem("Butter Schezwan Dosa", 110);
        addFoodItem("Butter Corn Dosa", 110);
        addFoodItem("Paneer Masala Dosa", 120);
        addFoodItem("Paneer Cheese Dosa", 135);
        addFoodItem("Kaju Dosa", 130);
        addFoodItem("Spicy Babycorn Dosa", 130);
        addFoodItem("Cheese Burst Dosa", 140);
        addFoodItem("Ghee Karam Dosa", 140);
        addFoodItem("Butter Chicken", 150);
        addFoodItem("Kadai Chicken", 160);
        addFoodItem("Mughlai Chicken Curry", 160);
        addFoodItem("Hyderabadi Chicken Curry", 170);
        addFoodItem("Dum ka Chicken", 170);
        addFoodItem("Egg Curry", 150);
        addFoodItem("Paneer Butter Masala", 150);
        addFoodItem("Tomato Curry", 130);
        addFoodItem("Plain Naan", 50);
        addFoodItem("Butter Naan", 60);
        addFoodItem("Garlic Naan", 80);
        addFoodItem("Veg Fried Rice", 100);
        addFoodItem("Egg Fried Rice", 120);
        addFoodItem("Paneer Fried Rice", 140);
        addFoodItem("Chicken Fried Rice", 160);
        addFoodItem("Mushroom Fried Rice", 160);
        addFoodItem("Veg Noodles", 100);
        addFoodItem("Egg Noodles", 120);
        addFoodItem("Paneer Noodles", 160);
        addFoodItem("Chicken Noodles", 160);
        addFoodItem("Tandoori Chicken (Half)", 180);
        addFoodItem("Tandoori Chicken (Full)", 320);
        addFoodItem("Chicken Wings", 150);

// Starters
        addFoodItem("Veg Manchurian", 120);
        addFoodItem("Gobi Manchurian", 120);
        addFoodItem("Crispy Corn", 120);
        addFoodItem("Baby Corn Manchurian", 120);
        addFoodItem("Egg Manchurian", 120);
        addFoodItem("Egg Chilli", 130);
        addFoodItem("Paneer Manchurian", 140);
        addFoodItem("Chicken Manchurian", 140);
        addFoodItem("Chilli Chicken", 140);
        addFoodItem("Kaju Chicken", 160);
        addFoodItem("Chicken Roast", 160);
        addFoodItem("Ginger Chicken", 150);
        addFoodItem("Chicken 65", 150);
        addFoodItem("Chilli Paneer", 150);
        addFoodItem("Egg 65", 130);
        addFoodItem("Mushroom Manchurian", 150);
        addFoodItem("Chicken Drum Sticks (8 pcs)", 180);
        addFoodItem("Chicken Wings (8 pcs)", 200);
        addFoodItem("Schezwan Prawns", 240);
        addFoodItem("Chilly Prawns", 220);
        addFoodItem("Crispy Prawns", 220);
        addFoodItem("Fried Prawns", 230);
        addFoodItem("Garlic Prawns", 220);
        addFoodItem("Chilli Fish", 180);
        addFoodItem("Apollo Fish", 200);
        addFoodItem("Ginger Fish", 200);
        addFoodItem("Finger Fish", 200);
        addFoodItem("Fried Fish", 220);
        addFoodItem("Garlic Fish", 200);
        addFoodItem("Stick Fish", 180);
        addFoodItem("Fish Cutlet", 200);
        addFoodItem("Schezwan Fish", 220);

// Soups
        addFoodItem("Tomato Soup", 100);
        addFoodItem("Veg Corn Soup", 110);
        addFoodItem("Veg Manchow Soup", 110);
        addFoodItem("Veg Hot & Sour Soup", 120);
        addFoodItem("Veg Clear Soup", 120);
        addFoodItem("Lemon Coriander Soup", 120);
        addFoodItem("Mushroom Soup", 130);
        addFoodItem("Chicken Clear Soup", 140);
        addFoodItem("Chicken Corn Soup", 140);
        addFoodItem("Chicken Manchow Soup", 140);
        addFoodItem("Chicken Hot & Sour Soup", 140);
        addFoodItem("Chicken Iam Form Soup", 150);

// Tandoori
        addFoodItem("Paneer Tikka", 160);
        addFoodItem("Veg Hara Bhara Kebab", 160);
        addFoodItem("Veg Seekh Kebab", 160);
        addFoodItem("Tandoori Mushroom", 160);
        addFoodItem("Tandoori BabyCorn", 150);
        addFoodItem("Chicken Tikka Kebab", 150);
        addFoodItem("Chicken Malai Kebab", 150);
        addFoodItem("Chicken Hariyali Kebab", 150);
        addFoodItem("Chicken Tangdi Kebab (Half)", 150);
        addFoodItem("Chicken Tangdi Kebab (Full)", 260);
        addFoodItem("Chicken Garlic Kebab", 150);
        addFoodItem("Chicken Cheese Kalmi Kebab (Half)", 160);
        addFoodItem("Chicken Cheese Kalmi Kebab (Full)", 300);
        addFoodItem("Tandoori Chicken (Half)", 250);
        addFoodItem("Tandoori Chicken (Full)", 480);
        addFoodItem("Tandoori Drumsticks", 200);
        addFoodItem("Tandoori Chicken Wings", 180);
        addFoodItem("Chicken Reshmi Tikka", 150);

    }
    public void  addZuZuMenu(){
        addFoodItem("Rava Dosa", 60);
        addFoodItem("Onion Rava Dosa", 70);
        addFoodItem("Plain Dosa", 40);
        addFoodItem("Masala Dosa", 55);
        addFoodItem("Onion Dosa", 50);
        addFoodItem("Paneer Rava Masala Dosa", 85);
        addFoodItem("Onion Masala Dosa", 65);
        addFoodItem("Ragi Dosa", 70);
        addFoodItem("Pesarattu (Pesara Dosa)", 110);
        addFoodItem("Onion Pesarattu", 140);
        addFoodItem("Pizza Dosa", 140);
        addFoodItem("Butter Masala Dosa", 110);
        addFoodItem("Butter Cheese Dosa", 110);
        addFoodItem("Butter Schezwan Dosa", 110);
        addFoodItem("Butter Corn Dosa", 100);
        addFoodItem("Paneer Dosa", 120);
        addFoodItem("Paneer Masala Dosa", 130);
        addFoodItem("Paneer Cheese Dosa", 135);
        addFoodItem("Kaju Dosa", 130);
        addFoodItem("Kaju Paneer Dosa", 140);
        addFoodItem("Cheese Dosa", 110);
        addFoodItem("Double Cheese Dosa", 120);
        addFoodItem("Special Karam Egg Dosa", 140);
        addFoodItem("Spicy Chicken Curry Dosa", 140);
        addFoodItem("Butter Uttapam", 80);
        addFoodItem("Cheese Uttapam", 100);
        addFoodItem("Kaju Uttapam", 140);
        addFoodItem("Paneer Uttapam", 120);
        addFoodItem("Masala Uttapam", 75);
        addFoodItem("Plain Idli (4pc)", 40);
        addFoodItem("Butter Idli", 45);
        addFoodItem("Plain Ghee Idli", 60);
        addFoodItem("Tava Idli", 75);
        addFoodItem("Guntur Ghee Idli", 80);
        addFoodItem("Paneer Tava Idli", 100);
        addFoodItem("Veg Fried Rice", 120);
        addFoodItem("Gobi Fried Rice", 130);
        addFoodItem("Egg Fried Rice", 130);
        addFoodItem("Chicken Fried Rice", 160);
        addFoodItem("Paneer Fried Rice", 160);
        addFoodItem("Prawn Fried Rice", 240);
        addFoodItem("Babycorn Fried Rice", 140);
        addFoodItem("Mushroom Fried Rice", 160);
        addFoodItem("Veg Noodles", 100);
        addFoodItem("Egg Noodles", 120);
        addFoodItem("Double Egg Noodles", 140);
        addFoodItem("Chicken Noodles", 150);
        addFoodItem("Paneer Noodles", 160);
        addFoodItem("Pani Puri (6pcs)", 80);
        addFoodItem("Dahi Puri (5pcs)", 80);
        addFoodItem("Sev Puri (5pcs)", 60);
        addFoodItem("Masala Puri (5pcs)", 60);
        addFoodItem("Bhelpuri", 60);
        addFoodItem("Papidi Bhel", 80);
        addFoodItem("Nachos Bhel", 100);
        addFoodItem("Dabeli (1pc)", 30);
        addFoodItem("Cheese Dabeli (1pc)", 40);
        addFoodItem("Pav Bhaji (Makhan Wale)", 100);
        addFoodItem("Masala Pav Bhaji", 120);
        addFoodItem("Paneer Pav Bhaji", 140);
        addFoodItem("Extra Pav", 20);
        addFoodItem("Chole Bature", 90);
        addFoodItem("Paneer Chole Bature", 110);
        addFoodItem("Rasmalai", 40);
        addFoodItem("Gulabjamun", 40);
        addFoodItem("Rasagulla", 40);
        addFoodItem("Rajbhog", 50);
    }
}

// Main class to run the menu system
//class temp {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        FoodMenu menu = new FoodMenu();
//
//        // Adding food items from different menus
//        menu.addShakersMoversMenu();
//        menu.addOliveMenu();
//        menu.addZuZuMenu();
//
//        // Asking user for budget
//        System.out.print("Enter your budget: ");
//        int budget = scanner.nextInt();
//        menu.displayMenuWithinBudget(budget);
//
//        scanner.close();
//    }
//}
