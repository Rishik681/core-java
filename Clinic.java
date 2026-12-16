class Clinic {
    static void ClinicInfo(String hospitalName) {
        System.out.println(hospitalName);
    }

    static void ClinicInfo(int totalBeds, int icuUnits) {
        System.out.println(totalBeds);
        System.out.println(icuUnits);
    }

    static void ClinicInfo(long emergencyPhone, float rating, boolean is24Hours) {
        System.out.println(emergencyPhone);
        System.out.println(rating);
        System.out.println(is24Hours);
    }

    static void ClinicInfo(char blockCode, int doctorsCount, double consultationFee, boolean hasAmbulance) {
        System.out.println(blockCode);
        System.out.println(doctorsCount);
        System.out.println(consultationFee);
        System.out.println(hasAmbulance);
    }

    static void ClinicInfo(String city, int floors, int nursesCount, float opdTiming, boolean acceptsInsurance) {
        System.out.println(city);
        System.out.println(floors);
        System.out.println(nursesCount);
        System.out.println(opdTiming);
        System.out.println(acceptsInsurance);
    }
}
