package MyAssignment;

class Device {
    void start() {
        System.out.println("Device starting");
    }
}

class Mobile extends Device {
    void calling() {
        System.out.println("Calling feature");
    }
}

class SmartPhone extends Mobile {
    void internet() {
        System.out.println("Internet feature");
    }

    public static void main(String[] args) {
        SmartPhone s = new SmartPhone();
        s.start();
        s.calling();
        s.internet();
    }
}
