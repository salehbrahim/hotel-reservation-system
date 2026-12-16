package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import model.Employee;
import service.HotelSystem;

public class DashboardFrame extends JFrame {

    private final HotelSystem hotel;
    private final Employee employee;

    private final JTabbedPane tabs = new JTabbedPane();

    public DashboardFrame(HotelSystem hotel, Employee employee) {

        this.hotel = hotel;
        this.employee = employee;

        setTitle("Hotel Reservation System - Dashboard");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 64, 100));
        header.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Hotel Reservation System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel userInfo = new JLabel(
                employee.getName() + " | " + employee.getRole());

        userInfo.setForeground(Color.WHITE);

        JButton logoutButton = new JButton("Logout");

        logoutButton.addActionListener(e -> {

            dispose();
            new LoginFrame().setVisible(true);

        });

        JPanel rightPanel = new JPanel(new FlowLayout());
        rightPanel.setOpaque(false);

        rightPanel.add(userInfo);
        rightPanel.add(logoutButton);

        header.add(title, BorderLayout.WEST);
        header.add(rightPanel, BorderLayout.EAST);

        mainPanel.add(header, BorderLayout.NORTH);

        // User permissions
        switch (employee.getRole()) {

        case "Admin":
            tabs.addTab("Employees", new EmployeePanel(hotel, employee));
            break;

        case "Manager":
            tabs.addTab("Rooms", new RoomPanel(hotel));
            tabs.addTab("Reports", new ReportPanel(hotel));
            break;
            
        case "Receptionist":
            tabs.addTab("Guests", new GuestPanel(hotel));
            tabs.addTab("Reservations", new ReservationPanel(hotel));
            break;
        }

        mainPanel.add(tabs, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void addPage(String name) {

        JPanel panel = new JPanel(new BorderLayout());

        JLabel label = new JLabel(
                name + " Management - Coming Soon",
                SwingConstants.CENTER);

        label.setFont(new Font("Segoe UI", Font.BOLD, 24));

        panel.add(label, BorderLayout.CENTER);

        tabs.addTab(name, panel);
    }
}