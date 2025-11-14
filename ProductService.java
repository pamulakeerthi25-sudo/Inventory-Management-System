import java.sql.*;

public class ProductService {

    public void addProduct(Product p) throws Exception {
        Connection con = DB.getConnection();
        String q = "INSERT INTO products VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(q);
        pst.setInt(1, p.id);
        pst.setString(2, p.name);
        pst.setDouble(3, p.price);
        pst.setInt(4, p.quantity);
        pst.executeUpdate();
        System.out.println("Product Added Successfully!");
    }

    public void viewProducts() throws Exception {
        Connection con = DB.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        System.out.println("ID | Name | Price | Qty");
        while (rs.next()) {
            System.out.println(
                rs.getInt(1) + " | " +
                rs.getString(2) + " | " +
                rs.getDouble(3) + " | " +
                rs.getInt(4)
            );
        }
    }

    public void updateQuantity(int id, int qty) throws Exception {
        Connection con = DB.getConnection();
        String q = "UPDATE products SET quantity = ? WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(q);
        pst.setInt(1, qty);
        pst.setInt(2, id);
        pst.executeUpdate();
        System.out.println("Stock Updated!");
    }
}