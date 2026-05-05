package MyAssignment;

class Camera {
    void capture() {
        System.out.println("Capturing photo");
    }
}

class DSLRCamera extends Camera {
    void capture() {
        System.out.println("Capturing HD photo");
    }
}
