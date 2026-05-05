package MyAssignment;

class Employee {
    private int empId;
    private String empName;
    private double salary;

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpName() {
        return empName;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void displayDetails() {
        System.out.println("ID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Salary: " + salary);
    }
}

public class EncapsulationGetterSetter {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setEmpId(101);
        e.setEmpName("Rahul");
        e.setSalary(50000);

        e.displayDetails();
    }
}