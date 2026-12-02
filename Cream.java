class Cream{
public static void main(String[] args){
String Brand = "ponds";
double cost = 9747847d;
Cream.brand();
System.out.println("what is discount for cream");
 int price = Cream.discountForCream();
 System.out.println("discountForCream is :" + price);
 double cost = Cream.price1();
 System.out.println("price1 is :" + cost);
 //int finalPrice = Cream.price2();
 //System.out.println("Cream is :" + finalPrice);
 
 
}
static void brand(){
System.out.println("brand");
}
static int discountForCream(){
int discount = 45;
return discount;
}
static void price1(double price){
	System.out.println(price);
	
}
// static int price2(int cost){
	// int price = 669;
	 //ystem.out.println(cost);
	 //return price;
 //}
}