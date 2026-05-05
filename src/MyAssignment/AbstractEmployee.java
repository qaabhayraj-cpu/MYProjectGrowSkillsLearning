package MyAssignment;

abstract class EmployeeOne {
    abstract void calculateSalary();

    void employeeDetails() {
        System.out.println("Employee details");
    }
}

class FullTimeEmployee extends Employee {
    void calculateSalary() {
        System.out.println("Full-time salary");
    }
}

class PartTimeEmployee extends Employee {
    void calculateSalary() {
        System.out.println("Part-time salary");
    }
}
