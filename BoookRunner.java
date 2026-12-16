class BoookRunner {

    public static void main(String[] args) {
        Boook.bookInfo("Rajadhani");
        Boook.bookInfo("Small", "Long");
        Boook.bookInfo("Medium", 101, 200);
        Boook.bookInfo("Ruled", "Unruled", 50, 'A');
        Boook.bookInfo("Blue", true, 'B', 2.5f, true);
    }
}