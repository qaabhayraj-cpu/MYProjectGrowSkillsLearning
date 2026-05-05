package MyAssignment;

class Account {
    private String name;
    private double balance;

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Invalid balance!");
        } else {
            this.balance = balance;
        }
    }

    public void display() {
        System.out.println(name + " " + balance);
    }

    public static void main(String[] args) {
        Account a = new Account();
        a.setName("Raj");
        a.setBalance(1000);
        a.display();
    }
}
