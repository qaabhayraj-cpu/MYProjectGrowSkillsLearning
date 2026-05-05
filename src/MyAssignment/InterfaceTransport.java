package MyAssignment;

interface Transport {
    void booking();
}

class Bus implements Transport {
    public void booking() {
        System.out.println("Bus booked");
    }
}

class Flight implements Transport {
    public void booking() {
        System.out.println("Flight booked");
    }
}
