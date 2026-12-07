class CiniHub{
 static String [] seat = new String[60];
 static int count = 0;

static void bookSeat(String name){
	if(count<60){
		seat[count]=name;
		count++;
		System.out.println("ur seats is booked with name :" + name);
		
	}else{
			System.out.println("seats are full");
			}
	
	}
	static void getbookSeat(){
		for(int i = 0;i<60;i++){
			System.out.println(seat[i]);
		}
	}




}