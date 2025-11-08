package org.example.JavaAssignment;

import java.util.*;

public class BusinessSystemWithBouns {

    private static Scanner scanner = new Scanner(System.in);
    private static List<Employee> employees = new ArrayList<>();
    private static Map<Integer, Employee> employeeMap = new HashMap<>();

    public static void main(String[] args) {

        while(true) {
            System.out.println("\n=== Employee Menu ===");
            System.out.println("1. Add New Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Total Payroll");
            System.out.println("4. View Employee Count");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    viewTotalPayroll();
                    break;
                case 4:
                    System.out.println("Total Employees Created: " + Employee.getEmployeeCount());
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    //  إضافة موظف جديد
    private static void addEmployee() {
        System.out.println("Select Employee Type: 1-Manager, 2-SalesPerson, 3-Intern");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Base Salary: ");
        double baseSalary = scanner.nextDouble();
        scanner.nextLine();

        Employee emp = null;
        switch(type) {
            case 1:
                System.out.print("Enter Bonus: ");
                double bonus = scanner.nextDouble();
                scanner.nextLine();
                emp = new Manager(id, name, baseSalary, bonus);
                break;
            case 2:
                System.out.print("Enter Commission: ");
                double commission = scanner.nextDouble();
                scanner.nextLine();
                emp = new SalesPerson(id, name, baseSalary, commission);
                break;
            case 3:
                emp = new Intern(id, name, baseSalary);
                break;
            default:
                System.out.println("Invalid Employee Type.");
                return;
        }

        employees.add(emp);
        employeeMap.put(emp.getId(), emp);
        System.out.println("Employee added successfully!");
    }

    //  عرض جميع الموظفين مع الدور
    private static void viewAllEmployees() {
        if(employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for(Employee emp : employees) {
            System.out.println("-----------");
            emp.displayInfo();
            System.out.println("Calculated Salary: " + emp.calculateSalary());

            //  استخدام instanceof لتحديد الدور
            if(emp instanceof Manager) {
                System.out.println("Role: Manager");
            } else if(emp instanceof SalesPerson) {
                System.out.println("Role: SalesPerson");
            } else if(emp instanceof Intern) {
                System.out.println("Role: Intern");
            }
        }
    }

    //  حساب إجمالي المرتبات
    private static void viewTotalPayroll() {
        double total = 0;
        for(Employee emp : employees) {
            total += emp.calculateSalary();
        }
        System.out.println("Total Payroll: " + total);
    }
}
