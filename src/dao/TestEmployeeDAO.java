package dao;

import model.Employee;
import model.Receptionist;
import java.util.ArrayList;
import java.util.UUID;

public class TestEmployeeDAO {

    public static void main(String[] args) {

        EmployeeDAO employeeDAO = new EmployeeDAO();

        try {

            ArrayList<Employee> employees =
                    employeeDAO.getAllEmployees();

            for (Employee employee : employees) {

                System.out.println(
                        employee.getId() + " | "
                        + employee.getName() + " | "
                        + employee.getUsername() + " | "
                        + employee.getRole()
                );
            }

            System.out.println("Total Employees: "
                    + employees.size());

            if (employeeDAO.findEmployee(999) != null) {
                System.out.println("Test employee already exists.");
                return;
            }

            String password = UUID.randomUUID().toString();

            Employee newEmployee = new Receptionist(
                    999,
                    "Test Employee",
                    "0910000099",
                    "test_employee_999",
                    null
            );

            boolean added = employeeDAO.addEmployee(
                    newEmployee, password);

            System.out.println("Employee added: " + added);

            if (!added) {
                return;
            }

            try {

                Employee employee = employeeDAO.findEmployee(999);

                if (employee != null) {

                    System.out.println("Employee found: "
                            + employee.getName());

                    employee.setPhone("0920000099");

                    boolean updated =
                            employeeDAO.updateEmployee(employee);

                    System.out.println("Employee updated: " + updated);

                    Employee updatedEmployee =
                            employeeDAO.findEmployee(999);

                    if (updatedEmployee != null) {
                        System.out.println("New phone: "
                                + updatedEmployee.getPhone());
                    }
                }

                Employee loggedEmployee =
                        employeeDAO.login("test_employee_999", password);

                if (loggedEmployee != null) {

                    System.out.println("Login successful!");

                    System.out.println("Role: "
                            + loggedEmployee.getRole());

                } else {
                    System.out.println("Login failed!");
                }

                Employee wrongLogin =
                        employeeDAO.login(
                                "test_employee_999",
                                "wrongPassword"
                        );

                if (wrongLogin == null) {
                    System.out.println("Wrong password rejected!");
                }

            } finally {

                boolean deleted = employeeDAO.deleteEmployee(999);

                System.out.println("Employee deleted: " + deleted);
            }

            System.out.println("Total Employees: "
                    + employeeDAO.getAllEmployees().size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
