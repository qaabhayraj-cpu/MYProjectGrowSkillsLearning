package MyAssignment;

class Shapecheck {
    int length = 5;

    void square() {
        System.out.println("Square area: " + (length * length));
    }

    void rectangle(int w) {
        System.out.println("Rectangle area: " + (length * w));
    }

    void circle() {
        double area = 3.14 * length * length;
        System.out.println("Circle area: " + area);
    }

    public static void main(String[] args) {
        Shapecheck s = new Shapecheck();
        s.square();
        s.rectangle(4);
        s.circle();
    }
}
