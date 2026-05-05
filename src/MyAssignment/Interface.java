package MyAssignment;

interface Payment {
    void makePayment();
}

class UPI implements Payment {
    public void makePayment() {
        System.out.println("Payment done via UPI");
    }
}

class CreditCard implements Payment {
    public void makePayment() {
        System.out.println("Payment done via Credit Card");
    }

    public static void main(String[] args) {
        Payment p1 = new UPI();
        Payment p2 = new CreditCard();

        p1.makePayment();
        p2.makePayment();
    }
}
