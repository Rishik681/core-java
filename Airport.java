class Airport {
    static void airportInfo(int flightNumber) {
        System.out.println(flightNumber);
    }

    static void airportInfo(String airportName, char terminal) {
        System.out.println(airportName);
        System.out.println(terminal);
    }

    static void airportInfo(double distanceKm, float ticketPrice, boolean isInternational) {
        System.out.println(distanceKm);
        System.out.println(ticketPrice);
        System.out.println(isInternational);
    }

    static void airportInfo(int runways, int totalFlights, String city, boolean hasParking) {
        System.out.println(runways);
        System.out.println(totalFlights);
        System.out.println(city);
        System.out.println(hasParking);
    }

    static void airportInfo(long bookingNumber, String destination, float baggageWeight, int gateNumber, boolean isConfirmed) {
        System.out.println(bookingNumber);
        System.out.println(destination);
        System.out.println(baggageWeight);
        System.out.println(gateNumber);
        System.out.println(isConfirmed);
    }
}
