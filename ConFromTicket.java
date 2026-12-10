class ConFromTicket{

static String[] seats = new String[36];
	static int count = 0;

	
	
	static void bookseat(String name){
		if(count <36){
			seats[count] = name;
			count++;
			System.out.println("ur seat is booked with name :"+ name);
		}
		else{
		System.out.println("bus is full");
		}
		
	
	}
	
	static void getBookseat(){
		for(int i = 0; i<count;i++){
			System.out.println(seats[i]);
	}
	}
}



