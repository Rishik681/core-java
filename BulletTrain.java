class BulletTrain {
    static void trainInfo(int trainNumber) {
        System.out.println(trainNumber);
    }

    static void trainInfo(String trainName, char coachClass) {
        System.out.println(trainName);
        System.out.println(coachClass);
    }

    static void trainInfo(double distanceKm, float avgSpeed, boolean isExpress) {
        System.out.println(distanceKm);
        System.out.println(avgSpeed);
        System.out.println(isExpress);
    }

    static void trainInfo(int coaches, int totalSeats, String source, boolean hasPantry) {
        System.out.println(coaches);
        System.out.println(totalSeats);
        System.out.println(source);
        System.out.println(hasPantry);
    }

    static void trainInfo(long pnrNumber, String destination, float ticketPrice, int platformNo, boolean isConfirmed) {
        System.out.println(pnrNumber);
        System.out.println(destination);
        System.out.println(ticketPrice);
        System.out.println(platformNo);
        System.out.println(isConfirmed);
    }
}