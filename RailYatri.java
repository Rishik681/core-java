class RailYatri{

static String[] seats = new String[45];
static int count = 0;

static void bookSeat(String name){
	if(count<45){
		seats[count]= name;
		count++;
		System.out.println("ur seats are booked with :" + name);	
	} else{
		System.out.println("seats are full");
	}
}
static void getbookSeats(){
	for(int i = 0;i<45;i++){
		int b =i+1;
	System.out.println(" "  + b + " " + seats[i]);
}	
}

static void deleteSeat(int seatNo){
	if(seatNo != 0 && seatNo<count && seatNo<45 && seats[seatNo -1] != null){
		seats[seatNo -1] = null;
	 System.out.println("saets are been deleted");
	}else{
		System.out.println("invalid option");
	
}


}
}

