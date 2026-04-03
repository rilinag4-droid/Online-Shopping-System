package main;

import dao.*;
import java.util.Scanner;   // ✅ ADD THIS LINE

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        ProductDAO productDAO = new ProductDAO();
        CartDAO cartDAO = new CartDAO();
        OrderDAO orderDAO = new OrderDAO();

        int choice;

        do {
            System.out.println("\n1.Register\n2.Login\n3.View Products\n4.Add to Cart\n5.Place Order\n6.Exit");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Username: ");
                    String u = sc.next();
                    System.out.print("Password: ");
                    String p = sc.next();
                    System.out.print("Email: ");
                    String e = sc.next();
                    userDAO.register(u,p,e);
                    break;

                case 2:
                    System.out.print("Username: ");
                    String lu = sc.next();
                    System.out.print("Password: ");
                    String lp = sc.next();
                    boolean login = userDAO.login(lu,lp);
                    System.out.println(login ? "Login Success" : "Invalid");
                    break;

                case 3:
                    productDAO.showProducts();
                    break;

                case 4:
                    System.out.print("User ID: ");
                    int uid = sc.nextInt();
                    System.out.print("Product ID: ");
                    int pid = sc.nextInt();
                    System.out.print("Quantity: ");
                    int q = sc.nextInt();
                    cartDAO.addToCart(uid,pid,q);
                    break;

                case 5:
                    System.out.print("User ID: ");
                    int oid = sc.nextInt();
                    System.out.print("Total Amount: ");
                    double total = sc.nextDouble();
                    orderDAO.placeOrder(oid,total);
                    break;

            }

        } while(choice != 6);
    }
}