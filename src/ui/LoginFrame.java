package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Arrays;

import model.Employee;
import service.HotelSystem;

public class LoginFrame extends JFrame {

    private final HotelSystem hotel = new HotelSystem();

    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JButton loginButton = new JButton("Login");

    public LoginFrame() {

        setTitle("Hotel Reservation System");
        setSize(450, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout(15, 20));
        panel.setBorder(new EmptyBorder(25, 30, 25, 30));
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel(
                "Hotel Reservation System", SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        title.setForeground(new Color(30, 64, 100));

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 15));
        form.setBackground(Color.WHITE);

        form.add(new JLabel("Username:"));
        form.add(usernameField);

        form.add(new JLabel("Password:"));
        form.add(passwordField);

        loginButton.setBackground(new Color(30, 64, 100));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        loginButton.setFocusPainted(false);

        loginButton.addActionListener(e -> login());

        panel.add(title, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        panel.add(loginButton, BorderLayout.SOUTH);

        add(panel);

        getRootPane().setDefaultButton(loginButton);
    }

    private void login() {

        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        try {

            if (username.isEmpty() || password.length == 0) {

                JOptionPane.showMessageDialog(
                        this, "Please enter username and password.");

                return;
            }

            Employee employee = hotel.login(
                    username, new String(password));

            if (employee != null) {

                new DashboardFrame(hotel, employee).setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this, "Login error. Check database connection.");

            e.printStackTrace();

        } finally {
            Arrays.fill(password, '\0');
            passwordField.setText("");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}