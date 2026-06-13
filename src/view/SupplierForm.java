
        package view;

import dao.SupplierDAO;
import model.Supplier;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SupplierForm extends JFrame {

    JLabel titleLabel;
    JLabel lblName;
    JLabel lblPhone;
    JLabel lblEmail;
    JLabel lblDeleteId;

    JTextField txtName;
    JTextField txtPhone;
    JTextField txtEmail;
    JTextField txtDeleteId;

    JButton btnAdd;
    JButton btnView;
    JButton btnDelete;

    JTable table;
    JScrollPane scrollPane;
    DefaultTableModel model;

    public SupplierForm() {

        setTitle("Supplier Management");
        setSize(1000, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(new Color(44, 62, 80));

        titleLabel = new JLabel("Supplier Management");
        titleLabel.setBounds(150, 20, 300, 35);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel);

        lblName = new JLabel("Supplier Name");
        lblName.setBounds(60, 100, 120, 25);
        lblName.setForeground(Color.WHITE);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(220, 100, 220, 30);
        add(txtName);

        lblPhone = new JLabel("Phone");
        lblPhone.setBounds(60, 160, 120, 25);
        lblPhone.setForeground(Color.WHITE);
        add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(220, 160, 220, 30);
        add(txtPhone);

        lblEmail = new JLabel("Email");
        lblEmail.setBounds(60, 220, 120, 25);
        lblEmail.setForeground(Color.WHITE);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(220, 220, 220, 30);
        add(txtEmail);

        btnAdd = new JButton("ADD SUPPLIER");
        btnAdd.setBounds(220, 300, 180, 40);
        btnAdd.setBackground(new Color(52, 152, 219));
        btnAdd.setForeground(Color.WHITE);
        add(btnAdd);

        btnView = new JButton("VIEW SUPPLIERS");
        btnView.setBounds(220, 360, 180, 40);
        btnView.setBackground(new Color(46, 204, 113));
        btnView.setForeground(Color.WHITE);
        add(btnView);

        lblDeleteId = new JLabel("Supplier ID");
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
        model.addColumn("Supplier Name");
        model.addColumn("Phone");
        model.addColumn("Email");

        table = new JTable(model);

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(470, 50, 480, 340);
        add(scrollPane);

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Supplier supplier = new Supplier();

                supplier.setSupplierName(txtName.getText());
                supplier.setPhone(txtPhone.getText());
                supplier.setEmail(txtEmail.getText());

                SupplierDAO dao = new SupplierDAO();

                if (dao.addSupplier(supplier)) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Supplier Added Successfully"
                    );

                    txtName.setText("");
                    txtPhone.setText("");
                    txtEmail.setText("");

                    loadSuppliers();

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Failed to Add Supplier"
                    );
                }
            }
        });

        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                loadSuppliers();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    int id = Integer.parseInt(
                            txtDeleteId.getText());

                    SupplierDAO dao =
                            new SupplierDAO();

                    if (dao.deleteSupplier(id)) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Supplier Deleted Successfully"
                        );

                        txtDeleteId.setText("");

                        loadSuppliers();

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Supplier Not Found"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Enter Valid Supplier ID"
                    );
                }
            }
        });

        setVisible(true);
    }

    private void loadSuppliers() {

        model.setRowCount(0);

        SupplierDAO dao = new SupplierDAO();

        for (Supplier s : dao.getAllSuppliers()) {

            model.addRow(new Object[]{
                    s.getSupplierId(),
                    s.getSupplierName(),
                    s.getPhone(),
                    s.getEmail()
            });
        }
    }

    public static void main(String[] args) {
        new SupplierForm();
    }
}
