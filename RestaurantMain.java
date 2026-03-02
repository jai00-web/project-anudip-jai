package restaurant;

import java.util.Scanner;

public class RestaurantMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderService service = new OrderService();
        int choice;

        do {
            System.out.println("\n--- RESTAURANT ORDER MENU ---");
            System.out.println("1. Place Order");
            System.out.println("2. View Orders");
            System.out.println("3. Delete Order");
            System.out.println("4. Update Order Status");
            System.out.println("5. Search Order by ID");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Table Number: ");
                    int table = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Item Name: ");
                    String item = sc.nextLine();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Price per Item: ");
                    double price = sc.nextDouble();
                    service.placeOrder(name, table, item, qty, price);
                    break;

                case 2:
                    service.viewOrders();
                    break;

                case 3:
                    System.out.print("Enter Order ID to delete: ");
                    service.deleteOrder(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Order ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Status (Preparing/Served/Completed/Cancelled): ");
                    String status = sc.nextLine();
                    service.updateStatus(id, status);
                    break;

                case 5:
                    System.out.print("Enter Order ID: ");
                    service.searchOrder(sc.nextInt());
                    break;

                case 6:
                    System.out.println("👋 Exiting Restaurant System...");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}

