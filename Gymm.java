class Gymm{
	static void gymChart(){
		System.out.println("this are the steps which is followed");
		preWorkOut(10);
		
	}
	static void preWorkOut(int predrinks){
		System.out.println("A.for pre-workout eat this thinks:");
		System.out.println("1. drink one liter of milk");
		System.out.println("2. drink pre-workout");
		System.out.println("3. eat 2 banana");
		System.out.println("4. drink water with creatine");
		System.out.println(predrinks);
		warmUp(30,50);
	}
	static void warmUp(int pushps,int saetUps){
		System.out.println("B.for warmUp follow this thinks:");
		System.out.println("strech your hands and legs");
		System.out.println("hit 80 push ups");
		System.out.println("hit 50 pull ups");
		System.out.println(pushps);
		System.out.println(saetUps);
		
		workout("chest");
	}
	static void workout(String monday){
		System.out.println("C. for chest workout follow this thinks:");
		System.out.println("incline dumble press ");
		System.out.println("pecg fly");
		System.out.println("decline");
		System.out.println("flat dumble press");
		postWorkOut("friuts","WheyProtein");
	}
	static void postWorkOut(String snacks,String protein){
		System.out.println("D. for post workout follow this thinks:");
		System.out.println("milk banana ots butter and protein power");
		System.out.println("have dinner");
		System.out.println("half liter milk");
		System.out.println(snacks);
		System.out.println(protein);
		
		sleep(8);
	}
	static void sleep(int howmanyHours){
		System.out.println("E. sleep for 8 hrs");
		System.out.println(howmanyHours);
	}
}