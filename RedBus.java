class RedBus{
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
		System.out.println("-------------------ALL SEATS-----------------");
		for(int i = 0; i<36;i++){
			int seat = i+1;
			System.out.println( "seat no is " + seat + "------------"+seats[i]);
	}
	}
	
	
	
	
	/*static void update( String oldName ,String newName){
	/*	if("CHETHAN"==oldName){
			seats[count]=newName;
			System.out.println("seat is reserved to="+newName);
			count++;
			
		}
		else{
		System.out.println("seat is full");
		}
		
		
		
	}*/
	
	static void updateName(int seatNo  , String newName ){
		System.out.println("-------------updateing name-------------------");
		if(seatNo != 0  && seatNo <= 36){
			int index = seatNo - 1;
		    seats[index] = newName;
		}
		System.out.println("-------------updateing done -------------------");
		
		
		
		
	}
	
	
	static void deleteSeat(int seatNo){ //3   -1 1000 36 34
		
		if(seatNo != 0 && seatNo <= 36 && seatNo < count && seats[seatNo-1] != null){
			seats[seatNo-1] = null;
			System.out.println("seat has been deleted");
		}else{
			
			System.out.println("seat not found");
		}
		 //3-1=2
		
		
		
	}
	
	
	
}