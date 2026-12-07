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
	System.out.println(seats[i]);
}	
}
}
