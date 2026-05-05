package MyAssignment;

class Vehicle {
    void fuelType() {
        System.out.println("Runs on fuel");
    }
}

class ElectricCar extends Vehicle {
    void fuelType() {
        System.out.println("Runs on electricity");
    }
}

public class InheritanceMethodOverriding {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        ElectricCar e = new ElectricCar();

        v.fuelType();
        e.fuelType();
    }
}