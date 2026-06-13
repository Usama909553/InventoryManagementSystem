
        package view;

import dao.ProductDAO;
import model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProductForm extends JFrame {

    JLabel titleLabel;
    JLabel lblName;
    JLabel lblCategoryId;
    JLabel lblSupplierId;
    JLabel lblQuantity;
    JLabel lblPrice;
    JLabel lblDeleteId;

    JTextField txtName;
    JTextField txtCategoryId;
    JTextField txtSupplierId;
    JTextField txtQuantity;
    JTextField txtPrice;
    JTextField txtDeleteId;

    JButton btnAdd;
    JButton btnView;
    JButton btnDelete;

    JTable table;
    JScrollPane scrollPane;
    DefaultTableModel model;

    public ProductForm() {

        setTitle("Product Management");
        setSize(1000, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(new Color(44, 62, 80));

        titleLabel = new JLabel("Product Management");
        titleLabel.setBounds(170, 20, 300, 35);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel);

        lblName = new JLabel("Product Name");
        lblName.setBounds(60, 90, 120, 25);
        lblName.setForeground(Color.WHITE);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(220, 90, 220, 30);
        add(txtName);

        lblCategoryId = new JLabel("Category ID");
        lblCategoryId.setBounds(60, 140, 120, 25);
        lblCategoryId.setForeground(Color.WHITE);
        add(lblCategoryId);

        txtCategoryId = new JTextField();
        txtCategoryId.setBounds(220, 140, 220, 30);
        add(txtCategoryId);

        lblSupplierId = new JLabel("Supplier ID");
        lblSupplierId.setBounds(60, 190, 120, 25);
        lblSupplierId.setForeground(Color.WHITE);
        add(lblSupplierId);

        txtSupplierId = new JTextField();
        txtSupplierId.setBounds(220, 190, 220, 30);
        add(txtSupplierId);

        lblQuantity = new JLabel("Quantity");
        lblQuantity.setBounds(60, 240, 120, 25);
        lblQuantity.setForeground(Color.WHITE);
        add(lblQuantity);

        txtQuantity = new JTextField();
        txtQuantity.setBounds(220, 240, 220, 30);
        add(txtQuantity);

        lblPrice = new JLabel("Price");
        lblPrice.setBounds(60, 290, 120, 25);
        lblPrice.setForeground(Color.WHITE);
        add(lblPrice);

        txtPrice = new JTextField();
        txtPrice.setBounds(220, 290, 220, 30);
        add(txtPrice);

        btnAdd = new JButton("ADD PRODUCT");
        btnAdd.setBounds(220, 350, 180, 40);
        btnAdd.setBackground(new Color(52, 152, 219));
        btnAdd.setForeground(Color.WHITE);
        add(btnAdd);

        btnView = new JButton("VIEW PRODUCTS");
        btnView.setBounds(220, 410, 180, 40);
        btnView.setBackground(new Color(46, 204, 113));
        btnView.setForeground(Color.WHITE);
        add(btnView);

        lblDeleteId = new JLabel("Product ID");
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
        model.addColumn("Name");
        model.addColumn("Category");
        model.addColumn("Supplier");
        model.addColumn("Quantity");
        model.addColumn("Price");

        table = new JTable(model);

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(470, 50, 480, 340);
        add(scrollPane);

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    Product product = new Product();

                    product.setProductName(txtName.getText());
                    product.setCategoryId(Integer.parseInt(txtCategoryId.getText()));
                    product.setSupplierId(Integer.parseInt(txtSupplierId.getText()));
                    product.setQuantity(Integer.parseInt(txtQuantity.getText()));
                    product.setPrice(Double.parseDouble(txtPrice.getText()));

                    ProductDAO dao = new ProductDAO();

                    if (dao.addProduct(product)) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Product Added Successfully"
                        );

                        txtName.setText("");
                        txtCategoryId.setText("");
                        txtSupplierId.setText("");
                        txtQuantity.setText("");
                        txtPrice.setText("");

                        loadProducts();

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Failed to Add Product"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter valid data"
                    );
                }
            }
        });

        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                loadProducts();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    int id = Integer.parseInt(txtDeleteId.getText());

                    ProductDAO dao = new ProductDAO();

                    if (dao.deleteProduct(id)) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Product Deleted Successfully"
                        );

                        txtDeleteId.setText("");

                        loadProducts();

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Product Not Found"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Enter Valid Product ID"
                    );
                }
            }
        });

        setVisible(true);
    }

    private void loadProducts() {

        model.setRowCount(0);

        ProductDAO dao = new ProductDAO();

        for (Product p : dao.getAllProducts()) {

            model.addRow(new Object[]{
                    p.getProductId(),
                    p.getProductName(),
                    p.getCategoryId(),
                    p.getSupplierId(),
                    p.getQuantity(),
                    p.getPrice()
            });
        }
    }

    public static void main(String[] args) {
        new ProductForm();
    }
}
