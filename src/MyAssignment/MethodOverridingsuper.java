package MyAssignment;

class Hospital {
    void emergencyService() {
        System.out.println("General Emergency Service");
    }
}

class CityHospital extends Hospital {
    void emergencyService() {
        super.emergencyService();
        System.out.println("City Hospital Emergency");
    }
}
