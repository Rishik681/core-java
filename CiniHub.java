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
			int hbh =i+1;
			System.out.println( " " + hbh + " " +seat[i]);
		}
	}
	
	static void updateName(int seatNo ,String newName){
		System.out.println("************* updating name **************");
		if(seatNo !=0 && seatNo <=60){
			int index = seatNo-1;
			seat[index]=newName;
			index++;
		}
		System.out.println("**************** name as been updated ***************");
	}
	
	
	static void deleteSeat(int seatNo){
		if(seatNo !=0 && seatNo<=60 && seatNo<count && seat[seatNo-1] != null){
		seat[seatNo - 1] = null;
		System.out.println("seat are been deleted");
		
	}else{
		System.out.println(" -------invalid------");
	}
	}


}