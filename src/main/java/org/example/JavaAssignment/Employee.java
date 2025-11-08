package org.example.JavaAssignment;

public abstract class  Employee {

    private int id ;
    private String name;
    private double baseSalary;
    private static int employeeCount = 0;

    //constructor
    public Employee (int id , String name , double baseSalary )
    {
        this.id = id ;
        this.name = name;
        this.baseSalary = baseSalary ;
        employeeCount++;

    }

    //getter and setter for all field
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    //abstract methods
    public abstract double calculateSalary();

    //print
    public void displayInfo()
    {   System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }

}
