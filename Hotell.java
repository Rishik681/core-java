class Hotell {
    static void hotelInfo(int roomNumber) {
        System.out.println(roomNumber);
    }

    static void hotelInfo(String hotelName, char roomType) {
        System.out.println(hotelName);
        System.out.println(roomType);
    }

    static void hotelInfo(double roomPrice, float rating, boolean isAvailable) {
        System.out.println(roomPrice);
        System.out.println(rating);
        System.out.println(isAvailable);
    }

    static void hotelInfo(int floors, int totalRooms, String location, boolean hasRestaurant) {
        System.out.println(floors);
        System.out.println(totalRooms);
        System.out.println(location);
        System.out.println(hasRestaurant);
    }

    static void hotelInfo(long bookingNumber, String customerName, float totalPrice, int guests, boolean isConfirmed) {
        System.out.println(bookingNumber);
        System.out.println(customerName);
        System.out.println(totalPrice);
        System.out.println(guests);
        System.out.println(isConfirmed);
    }
}
