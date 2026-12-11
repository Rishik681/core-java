class VishalMegaMart{
static String vegPrice = "300";
static void isOpen(){
System.out.println("mart is open");

}

static String items(){

String items = "veg   friut    ";
System.out.println("item are there ");
return items;
}


static void getPrice(String item){
	
	
	if(item == "veg"){
	
		System.out.println(vegPrice);
	}else if(item == "friut"){
		
		System.out.println("300");
	}
}


static int getOrder(int kgs, String item){
	
	
	if(item == "veg"){
		
		return vegPrice * kgs;
	}else{
	
		return 300 * kgs;
	}

	
	
	
	
	
}


}