class BigBasket{
public static void main(String[] args){
	
System.out.println("BigBasket items");
String product = "vegetables";
String product1 = "apple";
String product2 = "mango";
String product3 = "betroot";
String product4 = "sweetCorn";
String product5 = "biscets";
String product6 = "potato";
String product7 = "tomato";
String product8 = "beans";
String product9 = "sweetPatoto";
String product10 = "papaya";
String product11 = "maida";
String product12 = "cornFloor";
String product13 = "orange";
String product14 = "milk";
String product15 = "butter";
String product16 = "curd";
String product17 = "riceBag";
String product18 = "oil";

String [] selectedItems = {product10,product1,product12,product13,product15,product18,product7,product6,product2};
BigBasket.addToCart(selectedItems);
}
static void addToCart(String[] items){
	for(String product: items){
		System.out.println("Selected Items : "+ product);
	}
}
}