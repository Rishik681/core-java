class AirportRunner {
    public static void main(String[] args) {
        Airport.airportInfo(12627);
        Airport.airportInfo("Kempegowda Airport", 'A');
        Airport.airportInfo(2500.5, 4500.5f, true);
        Airport.airportInfo(4, 250, "Bengaluru", true);
        Airport.airportInfo(4512896321L, "Delhi", 25.5f, 12, true);
    }
}