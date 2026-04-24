package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // Loading products from file
        List<Product> products = FileManager.getProducts();

        // Creating shopping cart
        ShoppingCart cart = new ShoppingCart();

        int choice = 0;

        // Menu looop
        while (choice != 3) {

            System.out.println("\n----- ONLINE STORE ----");
            System.out.println("1. Display Products");
            System.out.println("2. Display Cart");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = scan.nextInt();
            scan.nextLine();

            // DISPLAYIN PRODUCTS
            if (choice == 1) {

                System.out.println("\n--- Product List ---");

                for (Product product : products) {
                    System.out.println(product);
                }

                System.out.print("\nEnter Product ID to add to cart: ");
                String id = scan.nextLine();

                Product selectedProduct = selectProductBySku(products, id);

                if (selectedProduct != null) {
                    cart.addToCart(selectedProduct);
                    System.out.println("Product added to cart!");
                } else {
                    System.out.println("Product not found.");
                }
            }

            // DISPLAY CART
            else if (choice == 2) {

                System.out.println("\n--- Your Cart ---");

                for (Product product : cart.cart) {
                    System.out.println(product);
                }

                double total = cart.getCartTotal();
                System.out.println("Total: $" + total);

                System.out.println("\n1. Remove Product");
                System.out.println("2. Checkout");
                System.out.println("3. Back");

                int cartChoice = scan.nextInt();
                scan.nextLine();

                // REMOVE PRODUCT
                if (cartChoice == 1) {
                    System.out.print("Enter Product ID to remove: ");
                    String removeId = scan.nextLine();

                    Product removeProduct = selectProductBySku(cart.cart, removeId);

                    if (removeProduct != null) {
                        cart.removeFromCart(removeProduct);
                        System.out.println("Product removed!");
                    } else {
                        System.out.println("Product not found in cart.");
                    }
                }

                // CHECKOUT
                else if (cartChoice == 2) {

                    System.out.print("Enter payment amount: $");
                    double payment = scan.nextDouble();
                    scan.nextLine();

                    if (payment >= total) {
                        double change = payment - total;

                        System.out.println("\n===== RECEIPT =====");
                        for (Product product : cart.cart) {
                            System.out.println(product);
                        }

                        System.out.println("Sales Total: $" + total);
                        System.out.println("Amount Paid: $" + payment);
                        System.out.println("Change Given: $" + change);
                        System.out.println("Thank you for shopping!");

                        cart.cart.clear(); // clear cart after checkout
                    } else {
                        System.out.println("Not enough payment.");
                    }
                }
            }

            // EXIT
            else if (choice == 3) {
                System.out.println("Thank you for shopping!");
            }

            else {
                System.out.println("Invalid choice.");
            }
        }

        scan.close();
    }

    // Finding
    public static Product selectProductBySku(List<Product> products, String sku) {

        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(sku)) {
                return product;
            }
        }

        return null;
    }
}