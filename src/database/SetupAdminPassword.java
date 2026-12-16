package database;

import service.PasswordUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class SetupAdminPassword {

    public static void main(String[] args) {

        JPasswordField field = new JPasswordField();

        int option = JOptionPane.showConfirmDialog(
                null, field, "Set Admin Password",
                JOptionPane.OK_CANCEL_OPTION);

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        char[] password = field.getPassword();

        try {

            if (password.length < 8) {
                JOptionPane.showMessageDialog(
                        null, "Use at least 8 characters.");
                return;
            }

            String hash = PasswordUtil.hashPassword(
                    new String(password));

            String sql = "UPDATE Employees SET password_hash = ? "
                    + "WHERE username = 'admin' AND role = 'Admin' "
                    + "AND password_hash LIKE 'TEST[_]HASH[_]%'";

            try (Connection con = DatabaseConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, hash);

                if (ps.executeUpdate() > 0) {
                    JOptionPane.showMessageDialog(
                            null, "Admin password set successfully!");
                } else {
                    JOptionPane.showMessageDialog(
                            null, "Admin already configured or not found.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            java.util.Arrays.fill(password, '\0');
            field.setText("");
        }
    }
}