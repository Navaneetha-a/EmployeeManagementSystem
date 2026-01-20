package com.emp.ems;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {

    public void addEmployee(Employee emp) {

        String sql = "INSERT INTO employee (emp_name, emp_salary, emp_department) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getEmpName());
            ps.setDouble(2, emp.getEmpSalary());
            ps.setString(3, emp.getEmpDepartment());

            ps.executeUpdate();
            System.out.println("Employee added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewAllEmployees() {

        String sql = "SELECT * FROM employee";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " | " +
                        rs.getString("emp_name") + " | " +
                        rs.getDouble("emp_salary") + " | " +
                        rs.getString("emp_department")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void getEmployeeById(int id) {

        String sql = "SELECT * FROM employee WHERE emp_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " | " +
                        rs.getString("emp_name") + " | " +
                        rs.getDouble("emp_salary") + " | " +
                        rs.getString("emp_department")
                );
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateEmployee(Employee emp) {

        String sql = "UPDATE employee SET emp_name=?, emp_salary=?, emp_department=? WHERE emp_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getEmpName());
            ps.setDouble(2, emp.getEmpSalary());
            ps.setString(3, emp.getEmpDepartment());
            ps.setInt(4, emp.getEmpId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void deleteEmployee(int id) {

        String sql = "DELETE FROM employee WHERE emp_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("Employee not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}