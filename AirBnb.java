class AirBnb{

static String[] rooms = new String[30];
static int count = 0;

static void RoomBooking(String name){
	if(count<30){
		rooms[count] = name;
		count++;
		System.out.println("ur rooms are booked with :" + name);
	}else{
		System.out.println("rooms are booked");
	}
	
}
static void getRooms(){
	for(int i =0;i<count;i++){
		System.out.println(rooms[i]);
	}
}


}