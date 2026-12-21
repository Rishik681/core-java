class Bike{

	Bike(){
	System.out.println("it conatin comstructor bike");
	}
	Bike(int price){
		System.out.println("the bike price is ="+price);
	}
	Bike(int size,boolean available){
		System.out.println("the bike size is ="+size);
		System.out.println("the bike is available is="+available);
	}
	Bike(int weight ,double length,char symbol){
		System.out.println("the bike weight is ="+weight);
		System.out.println("the bike length is ="+length);
		System.out.println("the bike symbol is ="+symbol);
	}
	Bike(long product,int discount,int totalPrice,String brand){
		System.out.println("the bike product is ="+product);
		System.out.println("the bike discount is =" + discount);	
		System.out.println("the bike totalPrice is =" + totalPrice);	
		System.out.println("the bike brand is =" + brand);	
		}
		static void theBikeBrandPresent(){
			System.out.println("yes the brand is present");
		}


}