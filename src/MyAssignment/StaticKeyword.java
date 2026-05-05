package MyAssignment;

class Studentt {
    static String collegeName = "ABC College";
    String nameone;
    int rollNum;

    void display() {
        System.out.println(nameone + " " + rollNum + " " + collegeName);
    }

    public static void main(String[] args) {
        Studentt s1 = new Studentt();
        s1.nameone = "Amit";
        s1.rollNum = 1;

        Studentt s2 = new Studentt();
        s2.nameone = "Riya";
        s2.rollNum = 2;

        s1.display();
        s2.display();
    }
}
