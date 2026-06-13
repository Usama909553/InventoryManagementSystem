package dao;

import database.DatabaseConnection;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProductDAO {

    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products(product_name, category_id, supplier_id, quantity, price) VALUES(?,?,?,?,?)";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, product.getProductName());
            pst.setInt(2, product.getCategoryId());
            pst.setInt(3, product.getSupplierId());
            pst.setInt(4, product.getQuantity());
            pst.setDouble(5, product.getPrice());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<Product> getAllProducts() {

        ArrayList<Product> list = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Product product = new Product();

                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setCategoryId(rs.getInt("category_id"));
                product.setSupplierId(rs.getInt("supplier_id"));
                product.setQuantity(rs.getInt("quantity"));
                product.setPrice(rs.getDouble("price"));

                list.add(product);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    public boolean deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE product_id=?";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}