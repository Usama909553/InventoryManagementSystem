package dao;

import database.DatabaseConnection;
import model.Supplier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class SupplierDAO {

    public boolean addSupplier(Supplier supplier) {

        String sql =
                "INSERT INTO suppliers(supplier_name, phone, email) VALUES(?,?,?)";

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1,
                    supplier.getSupplierName());

            pst.setString(2,
                    supplier.getPhone());

            pst.setString(3,
                    supplier.getEmail());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<Supplier> getAllSuppliers() {

        ArrayList<Supplier> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM suppliers";

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(sql);

            ResultSet rs =
                    pst.executeQuery();

            while (rs.next()) {

                Supplier supplier =
                        new Supplier();

                supplier.setSupplierId(
                        rs.getInt("supplier_id"));

                supplier.setSupplierName(
                        rs.getString("supplier_name"));

                supplier.setPhone(
                        rs.getString("phone"));

                supplier.setEmail(
                        rs.getString("email"));

                list.add(supplier);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    public boolean deleteSupplier(int id) {

        String sql =
                "DELETE FROM suppliers WHERE supplier_id=?";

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