class Swiggy{
	public static void main(String[] args){
		
		String food = "dosa";
		String food1 = "idly";
		String food2 = "chapati";
		String food3 = "parota";
		String food4 = "chickenCurry";
		String food5 = "chickenShavarma";
		String food6 = "chickenGrill";
		String food7 = "chickenBiriyani";
		String food8 = "chickenKabbad";
		String food9 = "chickenChops";
		String food10 = "chickenDosa";
		String food11 = "chickenFry";
		String food12 = "VegCurry";
		String food13 = "PannerCurry";
		String food14 = "FishCurry";
		String food15 = "MuttonCurry";
		String food16 = "ChillyChicken";
		String food17 = "Curry";
		
		String[] SelectedList = {food1,food12,food14,food8,food9,food13,food6,food6,food3};
		
		Swiggy.AddToCart(SelectedList);
		
	}
	static void AddToCart(String[] item){
		for(String foods :item){
			System.out.println("selected items : " + foods);
		}
		
	}
}