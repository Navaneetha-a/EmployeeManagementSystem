package com.emp.ems;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    System.out.print("Enter Department: ");
                    sc.nextLine();
                    String dept = sc.nextLine();

                    Employee emp = new Employee(0, name, salary, dept);
                    dao.addEmployee(emp);
                    break;

                case 2:
                    dao.viewAllEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    dao.getEmployeeById(id);
                    break;

                case 4:
                    System.out.print("Enter Employee ID to Update: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter New Name: ");
                    sc.nextLine();
                    String uname = sc.nextLine();

                    System.out.print("Enter New Salary: ");
                    double usalary = sc.nextDouble();

                    System.out.print("Enter New Department: ");
                    sc.nextLine();
                    String udept = sc.nextLine();

                    Employee uemp = new Employee(uid, uname, usalary, udept);
                    dao.updateEmployee(uemp);
                    break;

                case 5:
                    System.out.print("Enter Employee ID to Delete: ");
                    int did = sc.nextInt();
                    dao.deleteEmployee(did);
                    break;

                case 6:
                    System.out.println("Exiting application. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}