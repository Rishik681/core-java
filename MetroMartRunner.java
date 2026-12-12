class MetroMartRunner{

static String price = "300";
public static void main(String[] fgh){
	
	MetroMegaMart.isOpen();
	
	
	String items = VishalMegaMart.items();
	System.out.println(items);
	
	MetroMegaMart.getPrice("veg");
	
	int price  = MetroMegaMart.getOrder(2,"veg");
	System.out.println(price);


}
}