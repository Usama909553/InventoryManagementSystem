
        package view;

import dao.CategoryDAO;
import model.Category;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CategoryForm extends JFrame {

    JLabel titleLabel;
    JLabel lblCategory;
    JLabel lblDeleteId;

    JTextField txtCategory;
    JTextField txtDeleteId;

    JButton btnAdd;
    JButton btnView;
    JButton btnDelete;

    JTable table;
    JScrollPane scrollPane;
    DefaultTableModel model;

    public CategoryForm() {

        setTitle("Category Management");
        setSize(1000, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(new Color(44, 62, 80));

        titleLabel = new JLabel("Category Management");
        titleLabel.setBounds(150, 20, 300, 35);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel);

        lblCategory = new JLabel("Category Name");
        lblCategory.setBounds(60, 100, 120, 25);
        lblCategory.setForeground(Color.WHITE);
        add(lblCategory);

        txtCategory = new JTextField();
        txtCategory.setBounds(220, 100, 220, 30);
        add(txtCategory);

        btnAdd = new JButton("ADD CATEGORY");
        btnAdd.setBounds(220, 180, 180, 40);
        btnAdd.setBackground(new Color(52, 152, 219));
        btnAdd.setForeground(Color.WHITE);
        add(btnAdd);

        btnView = new JButton("VIEW CATEGORIES");
        btnView.setBounds(220, 240, 180, 40);
        btnView.setBackground(new Color(46, 204, 113));
        btnView.setForeground(Color.WHITE);
        add(btnView);

        lblDeleteId = new JLabel("Category ID");
        lblDeleteId.setBounds(500, 420, 100, 25);
        lblDeleteId.setForeground(Color.WHITE);
        add(lblDeleteId);

        txtDeleteId = new JTextField();
        txtDeleteId.setBounds(590, 420, 80, 30);
        add(txtDeleteId);

        btnDelete = new JButton("DELETE");
        btnDelete.setBounds(690, 420, 120, 30);
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.WHITE);
        add(btnDelete);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Category Name");

        table = new JTable(model);

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(470, 50, 450, 340);

        add(scrollPane);

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Category category = new Category();

                category.setCategoryName(
                        txtCategory.getText());

                CategoryDAO dao = new CategoryDAO();

                if (dao.addCategory(category)) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Category Added Successfully"
                    );

                    txtCategory.setText("");

                    loadCategories();

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Failed to Add Category"
                    );
                }
            }
        });

        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                loadCategories();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    int id =
                            Integer.parseInt(
                                    txtDeleteId.getText());

                    CategoryDAO dao =
                            new CategoryDAO();

                    if (dao.deleteCategory(id)) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Category Deleted Successfully"
                        );

                        txtDeleteId.setText("");

                        loadCategories();

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Category Not Found"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Enter Valid Category ID"
                    );
                }
            }
        });

        setVisible(true);
    }

    private void loadCategories() {

        model.setRowCount(0);

        CategoryDAO dao =
                new CategoryDAO();

        for (Category c : dao.getAllCategories()) {

            model.addRow(new Object[]{

                    c.getCategoryId(),
                    c.getCategoryName()
            });
        }
    }

    public static void main(String[] args) {
        new CategoryForm();
    }
}

