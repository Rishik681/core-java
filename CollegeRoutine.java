class CollegeRoutine {

    static void collegeRoutine() {

        System.out.println("This is my college routine");

        morning("Idli");
        afternoon("Rice", 150);
        evening("Tea", "Snacks");
        night("Dinner", "Assignment", 10);
    }

    static void morning(String breakfast) {
        System.out.println("1. Morning");
        System.out.println("I wake up at 7 AM");
        System.out.println("I get ready for college");
        System.out.println("I have my breakfast");
        System.out.println(breakfast);
    }

    static void afternoon(String lunch, int quantity) {
        System.out.println("2. Afternoon");
        System.out.println("I attend college");
        System.out.println("I have my lunch");
        System.out.println(lunch);
        System.out.println(quantity);
    }

    static void evening(String snacks, String drinks) {
        System.out.println("3. Evening");
        System.out.println("I return home");
        System.out.println(snacks);
        System.out.println(drinks);
    }

    static void night(String dinner, String work, int sleepingTime) {
        System.out.println("4. Night");
        System.out.println("I complete my work");
        System.out.println(dinner);
        System.out.println(work);
        System.out.println(sleepingTime);
    }
}