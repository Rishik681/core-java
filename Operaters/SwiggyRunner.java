class SwiggyRunner{
public static void main(String[] args){
String foodName = "masalaDosa";

int price = Swiggy.checkTheFood(foodName);
System.out.println(price);
}
}