package dao;

import database.DatabaseConnection;
import model.Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CategoryDAO {

    public boolean addCategory(Category category) {

        String sql =
                "INSERT INTO categories(category_name) VALUES(?)";

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1,
                    category.getCategoryName());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<Category> getAllCategories() {

        ArrayList<Category> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM categories";

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(sql);

            ResultSet rs =
                    pst.executeQuery();

            while (rs.next()) {

                Category category =
                        new Category();

                category.setCategoryId(
                        rs.getInt("category_id"));

                category.setCategoryName(
                        rs.getString("category_name"));

                list.add(category);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    public boolean deleteCategory(int id) {

        String sql =
                "DELETE FROM categories WHERE category_id=?";

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}