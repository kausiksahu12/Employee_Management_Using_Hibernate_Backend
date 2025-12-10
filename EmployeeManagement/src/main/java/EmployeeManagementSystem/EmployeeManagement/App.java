package EmployeeManagementSystem.EmployeeManagement;

/**
 * Hello world!
 */
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class App {
    static SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addEmployee(sc);
                case 2 -> viewEmployee(sc);
                case 3 -> updateEmployee(sc);
                case 4 -> deleteEmployee(sc);
                case 5 -> {
                    factory.close();
                    System.out.println("Application Closed ✅");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Choice ❌");
            }
        }
    }

    // ✅ CREATE
    static void addEmployee(Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Department: ");
        String dept = sc.next();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(name, dept, salary);
        session.save(emp);

        tx.commit();
        session.close();

        System.out.println("Employee Added Successfully ✅");
    }

    // ✅ READ
    static void viewEmployee(Scanner sc) {
        Session session = factory.openSession();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            System.out.println("ID: " + emp.getId());
            System.out.println("Name: " + emp.getName());
            System.out.println("Department: " + emp.getDepartment());
            System.out.println("Salary: " + emp.getSalary());
        } else {
            System.out.println("Employee Not Found ❌");
        }

        session.close();
    }

    // ✅ UPDATE
    static void updateEmployee(Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Employee ID to Update: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            System.out.print("Enter New Salary: ");
            emp.setSalary(sc.nextDouble());

            session.update(emp);
            tx.commit();
            System.out.println("Employee Updated ✅");
        } else {
            System.out.println("Employee Not Found ❌");
        }

        session.close();
    }

    // ✅ DELETE
    static void deleteEmployee(Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            session.delete(emp);
            tx.commit();
            System.out.println("Employee Deleted ✅");
        } else {
            System.out.println("Employee Not Found ❌");
        }

        session.close();
    }
}
