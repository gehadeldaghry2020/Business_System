package Main;

import org.example.JavaAssignment.Employee;
import org.example.JavaAssignment.Intern;
import org.example.JavaAssignment.Manager;
import org.example.JavaAssignment.SalesPerson;

import java.util.ArrayList;
import java.util.List;

public class BusinessSystem {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        Manager manager = new Manager(100 ,"Jehad" , 6000 ,300);
        employees.add(manager);


        SalesPerson salesPerson = new SalesPerson(101 , "Ahmed" , 5000 ,400 );
        employees.add(salesPerson);

        Intern intern = new Intern(102 , "Ali" , 0 );
        employees.add(intern);

        for (Employee emp : employees) {
            System.out.println("-----------");
            emp.displayInfo();
            System.out.println("Calculated Salary: " + emp.calculateSalary());


            if (emp instanceof Manager) {
                System.out.println("Role: Manager");
            } else if (emp instanceof SalesPerson) {
                System.out.println("Role: SalesPerson");
            } else if (emp instanceof Intern) {
                System.out.println("Role: Intern");
            }

        }



    }
}
