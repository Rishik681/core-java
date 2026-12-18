class ShoppingRoutine {

    static void shoppingRoutine() {

        System.out.println("This is my shopping routine");

        morning("Coffee");
        afternoon("Shopping", 5000);
        evening("Burger", "Juice");
        night("Dinner", "Watching movie", 11);
    }

    static void morning(String breakfast) {
        System.out.println("1. Morning");
        System.out.println("I wake up at 8 AM");
        System.out.println("I get ready");
        System.out.println(breakfast);
    }

    static void afternoon(String shopping, int amount) {
        System.out.println("2. Afternoon");
        System.out.println("I go to shopping mall");
        System.out.println(shopping);
        System.out.println(amount);
    }

    static void evening(String snacks, String drinks) {
        System.out.println("3. Evening");
        System.out.println("I take some rest");
        System.out.println(snacks);
        System.out.println(drinks);
    }

    static void night(String dinner, String activity, int sleepingTime) {
        System.out.println("4. Night");
        System.out.println("I return home");
        System.out.println(dinner);
        System.out.println(activity);
        System.out.println(sleepingTime);
    }
}