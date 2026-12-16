package dao;

import database.DatabaseConnection;
import model.Employee;
import model.Admin;
import model.Manager;
import model.Receptionist;
import service.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.security.GeneralSecurityException;

public class EmployeeDAO {

    private Employee createEmployee(ResultSet rs)
            throws SQLException {

        int id = rs.getInt("employee_id");
        String name = rs.getString("name");
        String phone = rs.getString("phone");
        String username = rs.getString("username");
        String role = rs.getString("role");

        switch (role) {

            case "Admin":
                return new Admin(id, name, phone, username, null);

            case "Manager":
                return new Manager(id, name, phone, username, null);

            case "Receptionist":
                return new Receptionist(id, name, phone, username, null);

            default:
                throw new SQLException("Invalid employee role");
        }
    }

    public ArrayList<Employee> getAllEmployees()
            throws SQLException {

        ArrayList<Employee> employees = new ArrayList<>();

        String sql = "SELECT employee_id, name, phone, username, role "
                + "FROM Employees ORDER BY employee_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                employees.add(createEmployee(rs));
            }
        }

        return employees;
    }

    public boolean addEmployee(Employee employee, String password)
            throws SQLException, GeneralSecurityException {

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        String sql = "INSERT INTO Employees "
                + "(employee_id, name, phone, username, password_hash, role) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employee.getId());
            ps.setString(2, employee.getName());
            ps.setString(3, employee.getPhone());
            ps.setString(4, employee.getUsername());
            ps.setString(5, PasswordUtil.hashPassword(password));
            ps.setString(6, employee.getRole());

            return ps.executeUpdate() > 0;
        }
    }

    public Employee findEmployee(int employeeId)
            throws SQLException {

        String sql = "SELECT employee_id, name, phone, username, role "
                + "FROM Employees WHERE employee_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return createEmployee(rs);
                }
            }
        }

        return null;
    }

    public boolean updateEmployee(Employee employee)
            throws SQLException {

        String sql = "UPDATE Employees SET name = ?, "
                + "phone = ?, username = ?, role = ? "
                + "WHERE employee_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getPhone());
            ps.setString(3, employee.getUsername());
            ps.setString(4, employee.getRole());
            ps.setInt(5, employee.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int employeeId)
            throws SQLException {

        String sql = "DELETE FROM Employees WHERE employee_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            return ps.executeUpdate() > 0;
        }
    }

    public Employee login(String username, String password)
            throws SQLException, GeneralSecurityException {

        String sql = "SELECT * FROM Employees WHERE username = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String hash = rs.getString("password_hash");

                    if (PasswordUtil.verifyPassword(password, hash)) {
                        return createEmployee(rs);
                    }
                }
            }
        }

        return null;
    }
    public boolean changePassword(int employeeId, String password)
            throws SQLException, GeneralSecurityException {

        String sql = "UPDATE Employees SET password_hash = ? "
                + "WHERE employee_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, PasswordUtil.hashPassword(password));
            ps.setInt(2, employeeId);

            return ps.executeUpdate() > 0;
        }
    }
}
