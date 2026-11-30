import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/store_db",
            "root",
            "password"
        );
    }
}

public class prodc {

    static Scanner sc = new Scanner(System.in);

    static void insertProduct() throws Exception {
        Connection con = DBConnection.getConnection();

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int quantity = sc.nextInt();

        String sql = "INSERT INTO products VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, category);
        ps.setDouble(4, price);
        ps.setInt(5, quantity);

        ps.executeUpdate();
        System.out.println("Product Added");

        con.close();
    }

    static void displayProducts() throws Exception {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            System.out.println(
                rs.getInt("product_id") + " " +
                rs.getString("product_name") + " " +
                rs.getString("category") + " " +
                rs.getDouble("price") + " " +
                rs.getInt("stock_quantity")
            );
        }

        con.close();
    }

    static void updateProduct() throws Exception {
        Connection con = DBConnection.getConnection();

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        String sql = "UPDATE products SET price=? WHERE product_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, price);
        ps.setInt(2, id);

        ps.executeUpdate();
        System.out.println("Product Updated");

        con.close();
    }

    static void deleteProduct() throws Exception {
        Connection con = DBConnection.getConnection();

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM products WHERE product_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("Product Deleted");

        con.close();
    }

    public static void main(String[] args) throws Exception {

        while (true) {
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertProduct();
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    updateProduct();
                    break;

                case 4:
                    deleteProduct();
                    break;

                case 5:
                    System.out.println("Thank You");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}