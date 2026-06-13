package view;

import dao.UserDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginForm extends JFrame {

    JLabel titleLabel;
    JLabel lblUsername;
    JLabel lblPassword;

    JTextField txtUsername;
    JPasswordField txtPassword;

    JButton btnLogin;

    public LoginForm() {

        setTitle("Inventory Management System");
        setSize(500, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(44, 62, 80));

        titleLabel = new JLabel("Inventory Management System");
        titleLabel.setBounds(70, 20, 400, 40);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel);

        lblUsername = new JLabel("Username");
        lblUsername.setBounds(70, 90, 100, 25);
        lblUsername.setForeground(Color.WHITE);
        lblUsername.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(180, 90, 200, 30);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        add(txtUsername);

        lblPassword = new JLabel("Password");
        lblPassword.setBounds(70, 140, 100, 25);
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(180, 140, 200, 30);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        add(txtPassword);

        btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(180, 210, 120, 40);
        btnLogin.setBackground(new Color(52, 152, 219));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword());

                UserDAO userDAO = new UserDAO();

                if (userDAO.login(username, password)) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Login Successful"
                    );

                    new Dashboard();

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Username or Password"
                    );
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}