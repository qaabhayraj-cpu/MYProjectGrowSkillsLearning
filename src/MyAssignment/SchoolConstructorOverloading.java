package MyAssignment;

class School {
    String name, address;
    int strength;

    School(String name, String address) {
        this.name = name;
        this.address = address;
    }

    School(String name, String address, int strength) {
        this.name = name;
        this.address = address;
        this.strength = strength;
    }

    void display() {
        System.out.println(name + " " + address + " " + strength);
    }

    public static void main(String[] args) {
        School s1 = new School("ABC", "Delhi");
        School s2 = new School("XYZ", "Mumbai", 500);

        s1.display();
        s2.display();
    }
}
