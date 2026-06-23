class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Employee extends Person {
    int empId;
    String designation;

    Employee(String name, int age, int empId, String designation) {
        super(name, age);
        this.empId = empId;
        this.designation = designation;
    }
}

class Salary extends Employee {
    int basic;
    int hra;
    int da;

    Salary(String name, int age, int empId, String designation,
           int basic, int hra, int da) {

        super(name, age, empId, designation);

        if (basic < 0 || hra < 0 || da < 0) {
            System.out.println("Salary components must be non-negative.");
        } else {
            this.basic = basic;
            this.hra = hra;
            this.da = da;
        }
    }

    void display() {
        int gross = basic + hra + da;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + empId);
        System.out.println("Designation: " + designation);
        System.out.println("Basic Salary: " + basic);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Gross Salary: " + gross);
    }
}

public class Main {
    public static void main(String[] args) {

        Salary s1 = new Salary("Riya",23,101,"SoftwareEngineer",30000,5000,3000);
        s1.display();
    }
}