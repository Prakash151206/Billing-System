import java.sql.*;
import java.util.Scanner;

public class BillingSystem {

    static final String DB_URL = "jdbc:mysql://localhost:3306/billing_db";
    static final String USER = "root";
    static final String PASS = "root"; // change if needed

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(DB_URL, USER, PASS);

            while (true) {
                System.out.println("\n==== BILLING SYSTEM ====");
                System.out.println("1. Add Product");
                System.out.println("2. View Products");
                System.out.println("3. Generate Bill");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        System.out.print("Enter Product Name: ");
                        String name = sc.next();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        String insert = "INSERT INTO products(name, price) VALUES (?, ?)";
                        PreparedStatement ps = con.prepareStatement(insert);
                        ps.setString(1, name);
                        ps.setDouble(2, price);
                        ps.executeUpdate();

                        System.out.println("Product Added!");
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM products");

                        System.out.println("\nID\tName\tPrice");
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + "\t" +
                                    rs.getString(2) + "\t" +
                                    rs.getDouble(3));
                        }
                        break;

                    case 3:
                        double total = 0;
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();

                        String query = "SELECT * FROM products WHERE id=?";
                        PreparedStatement ps2 = con.prepareStatement(query);
                        ps2.setInt(1, id);
                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.print("Enter Quantity: ");
                            int qty = sc.nextInt();

                            double price2 = rs2.getDouble("price");
                            total = price2 * qty;

                            System.out.println("\n--- BILL ---");
                            System.out.println("Product: " + rs2.getString("name"));
                            System.out.println("Price: " + price2);
                            System.out.println("Quantity: " + qty);
                            System.out.println("Total: " + total);
                        } else {
                            System.out.println("Product not found!");
                        }
                        break;

                    case 4:
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}