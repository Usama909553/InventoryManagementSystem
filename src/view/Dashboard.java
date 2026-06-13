package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame {

    JButton btnProducts;
    JButton btnCategories;
    JButton btnSuppliers;
    JButton btnLogout;

    JLabel title;

    public Dashboard() {

        setTitle("Inventory Management System");
        setSize(800, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(44, 62, 80));

        title = new JLabel("Inventory Management Dashboard");
        title.setBounds(180, 30, 500, 40);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        add(title);

        btnProducts = new JButton("PRODUCTS");
        btnProducts.setBounds(280, 120, 220, 50);
        btnProducts.setBackground(new Color(52, 152, 219));
        btnProducts.setForeground(Color.WHITE);
        btnProducts.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnProducts);

        btnCategories = new JButton("CATEGORIES");
        btnCategories.setBounds(280, 200, 220, 50);
        btnCategories.setBackground(new Color(46, 204, 113));
        btnCategories.setForeground(Color.WHITE);
        btnCategories.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnCategories);

        btnSuppliers = new JButton("SUPPLIERS");
        btnSuppliers.setBounds(280, 280, 220, 50);
        btnSuppliers.setBackground(new Color(155, 89, 182));
        btnSuppliers.setForeground(Color.WHITE);
        btnSuppliers.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnSuppliers);

        btnLogout = new JButton("LOGOUT");
        btnLogout.setBounds(280, 360, 220, 50);
        btnLogout.setBackground(new Color(231, 76, 60));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnLogout);

        btnProducts.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new ProductForm();
            }
        });

        btnCategories.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new CategoryForm();
            }
        });

        btnSuppliers.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new SupplierForm();
            }
        });

        btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                dispose();

                new LoginForm();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}