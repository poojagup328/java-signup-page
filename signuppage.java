import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class SignupPage extends JFrame implements ActionListener {
    JTextField nameField, emailField, phoneField;
    JPasswordField passwordField;
    JButton signupButton, loginButton;

    SignupPage() {
        setTitle("Signup");
        setSize(400, 300);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:"); nameLabel.setBounds(50, 30, 100, 30); add(nameLabel);
        nameField = new JTextField(); nameField.setBounds(150, 30, 150, 30); add(nameField);

        JLabel emailLabel = new JLabel("Email:"); emailLabel.setBounds(50, 70, 100, 30); add(emailLabel);
        emailField = new JTextField(); emailField.setBounds(150, 70, 150, 30); add(emailField);

        JLabel passwordLabel = new JLabel("Password:"); passwordLabel.setBounds(50, 110, 100, 30); add(passwordLabel);
        passwordField = new JPasswordField(); passwordField.setBounds(150, 110, 150, 30); add(passwordField);

        JLabel phoneLabel = new JLabel("Phone:"); phoneLabel.setBounds(50, 150, 100, 30); add(phoneLabel);
        phoneField = new JTextField(); phoneField.setBounds(150, 150, 150, 30); add(phoneField);

        signupButton = new JButton("Signup");
        signupButton.setBounds(50, 200, 100, 30); signupButton.addActionListener(this); add(signupButton);

        loginButton = new JButton("Login");
        loginButton.setBounds(200, 200, 100, 30); loginButton.addActionListener(this); add(loginButton);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            new LoginPage();
            dispose();
        } else {
            String name = nameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            String phone = phoneField.getText();

            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(name,email,password,phone) VALUES(?,?,?,?)");
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, password);
                ps.setString(4, phone);
                int i = ps.executeUpdate();
                if (i > 0) {
                    JOptionPane.showMessageDialog(this, "Signup Successful!");
                    new LoginPage();
                    dispose();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: Email may already exist");
            }
        }
    }

    public static void main(String[] args) {
        new SignupPage();
    }
}
