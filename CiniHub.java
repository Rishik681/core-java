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
		for(int i = 0;i<count;i++){
			int seat =i+1;
			System.out.println(seat[i]);
		}
	}
	
	static void updateName(int seatNo ,String newName){
		System.out.println("************* updating name **************");
		if(seatNo !=0 && seatNo <=60){
			int index = seatNo-0;
			seat[index]=newName;
		}
		System.out.println("**************** name as been updated ***************");
	}
	




}