class Blinkit{
public static void main(String[] args){

String product = "soap";
String product1 = "mysore sandal";
String product2 = "lux soap";
String product3 = "lifeBoy soap";
String product4 = "MobileCover";
String product5 = "charger";
String product6 = "glass";
String product7 = "slipper";
String product8 = "comb";
String product9 = "headPhones";
String product10 = "chips";
String product11 = "Tshirt";
String product12 = "MicroXerox";
String product13 = "xerox";
String product14 = "shirt";
String product15 = "pant";
String product16 = "pilow";
String product17 = "helmet";
String product18 = "paper";
String product19 = "keyChain";

String[] selectedItems = {product,product2,product5,product6,product14,product12};
Blinkit.AddToCart(selectedItems);

}
static void AddToCart(String[] items){
	for(String product: items){
		System.out.println("slected items is :" +product);
	}
}

}