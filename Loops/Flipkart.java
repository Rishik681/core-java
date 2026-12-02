class Flipkart{

public static void main(String[] args){
	
	System.out.println("Flipkart items:");
	String product1 = "Fan";
	String product2 = "Shoes";
	String product3 = "Slipper";
	String product4 = "Mobile";
	String product5 = "Charger";
	String product6	= "TV";
	String product7 = "Temper Glass";
	String product8 = "Sweather";
	String product9 = "Laptop";
	
	String[] selectedItems= {product1,product2,product4,product6};
	Flipkart.addToCart(selectedItems);
	
}
 static void addToCart(String[] items){
	 for(int i=0;i<=3;i++){
	 System.out.println(items[i]);
 }
     for(String a :items){
		 System.out.println("Selected items: "+a);
	 }
 }
 
}