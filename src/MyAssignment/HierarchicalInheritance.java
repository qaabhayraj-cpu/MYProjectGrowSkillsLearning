package MyAssignment;

class Course {
    void courseInfo() {
        System.out.println("Course Info");
    }
}

class Science extends Course {
    void lab() {
        System.out.println("Science Lab");
    }
}

class Commerce extends Course {
    void accounts() {
        System.out.println("Accounts Subject");
    }
}

class Arts extends Course {
    void drawing() {
        System.out.println("Drawing Subject");
    }
}
