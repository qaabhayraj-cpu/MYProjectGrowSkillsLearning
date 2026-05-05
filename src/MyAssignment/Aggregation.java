package MyAssignment;

class Engine {
    void engineInfo() {
        System.out.println("Engine details");
    }
}

class Car {
    Engine e = new Engine();

    void show() {
        e.engineInfo();
    }
}
