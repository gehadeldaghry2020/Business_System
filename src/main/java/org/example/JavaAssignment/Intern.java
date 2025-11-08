package org.example.JavaAssignment;

public class Intern extends Employee {


    public Intern (int id , String name , double baseSalary)
    {
        super(id , name , baseSalary);
    }


    public double calculateSalary()
    {
        return  3000 ;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Intern Fixed Salary: " + calculateSalary());

    }
}
