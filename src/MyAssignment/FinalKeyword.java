package MyAssignment;

class Bank {
    final String IFSC = "HDFC000123";

    final void showIFSC() {
        System.out.println(IFSC);
    }
}

// class HDFCBank extends Bank {
//     void showIFSC() {}  // ERROR: cannot override final method

