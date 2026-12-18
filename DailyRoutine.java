class DailyRoutine{
	static void dailyRoutine(){
		System.out.println("this are the thinks i do in daily");
		
		morning("oats");
		afternone("checken",250);
		evening("friuts","fresh juice");
		night("littleRice","sometask",1);
	}
	static void morning(String breakfast){
		System.out.println("1. in morning");
		System.out.println("wake up at 7");
		System.out.println("brush and fresh up at 7:30 ");
		System.out.println("i have my breakfast at 8");
		System.out.println(breakfast);
	}
	static void afternone(String lunch, int quantity){
		System.out.println("2. in afternone");
		System.out.println("i attend class upto 12:45");
		System.out.println("at 1:50 i have my lunch");
		System.out.println("i leave the clg at 2");
		System.out.println(lunch);
		System.out.println(quantity);
		
	}
	static void evening(String sancks,String drinks){
		System.out.println("i come home at 2:30 ");
		System.out.println("have some food");
		System.out.println(sancks);
		System.out.println(drinks);
	}
	static void night(String dinner,String work,int sleepingTime){
		System.out.println("i reach to home at 8:30");
		System.out.println("then i have my dinner");
		System.out.println("i do my coching work ");
		System.out.println(dinner);
		System.out.println(work);
		System.out.println(sleepingTime);
	}
}