package MyAssignment;

class Shape {
    void area() {
        System.out.println("Calculating area");
    }
}

class Rectangle extends Shape {
    void area() {
        System.out.println("Area of Rectangle");
    }
}

class Circle extends Shape {
    void area() {
        System.out.println("Area of Circle");
    }

    public static void main(String[] args) {
        Shape s;

        s = new Rectangle();
        s.area();

        s = new Circle();
        s.area();
    }
}
