class BikeRunner{
	public static void main(String[] args){
		Bike.theBikeBrandPresent();
		
		new Bike();
		new Bike(9200);
		new Bike(900,true);
		new Bike(620,932.5d,'B');
		new Bike(99999876l,93,1155,"KTM");
	}

}