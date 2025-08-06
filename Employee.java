import java.util.Scanner;

public class Employee {

    private int da, hra, salary, gross_amt;
    private String name, age;

    public Employee(String nm, String a, int s) {
        name = nm;
        age = a;
        salary = s;
        calculateGrossAmount();
    }

    private void calculateGrossAmount() {
        int basicSalary = salary;
        da = (int) (basicSalary * 0.8);
        hra = (int) (basicSalary * 0.3);
        gross_amt = basicSalary + da + hra;
    }

    public void displayDetails() {
        System.out.println("\nEmployee Details:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Basic Salary: " + salary);
        System.out.println("DA: " + da);
        System.out.println("HRA: " + hra);
        System.out.println("Gross Amount: " + gross_amt);
        calculate_grade();
    }

    public void calculate_grade() {
        if (gross_amt >= 100000) {
            System.out.println("Grade: A");
        } else if (gross_amt >= 80000) {
            System.out.println("Grade: B");
        } else if (gross_amt >= 60000) {
            System.out.println("Grade: C");
        } else if (gross_amt >= 40000) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: E");
        }
    }

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    Employee[] employees = new Employee[5];

    for (int i = 0; i < employees.length; i++) {
        System.out.println("\nEnter details for Employee " + (i + 1) + ":");

        System.out.print("Enter employee name: ");
        String name = sc.nextLine();

        System.out.print("Enter employee age: ");
        String age = sc.nextLine();

        System.out.print("Enter the basic salary: ");
        int salary = Integer.parseInt(sc.nextLine());

        employees[i] = new Employee(name, age, salary);
    }

    System.out.println("\n----- Employee Details -----");
    for (Employee emp : employees) {
        emp.displayDetails();
        }

    Employee highestSalaryEmp = employees[0];
    for (int i = 1; i < employees.length; i++) {
        if (employees[i].salary > highestSalaryEmp.salary) {
            highestSalaryEmp = employees[i];
            }
        }

    System.out.println("\nEmployee with the highest salary:");
    highestSalaryEmp.displayDetails();

    sc.close();
    }

}
