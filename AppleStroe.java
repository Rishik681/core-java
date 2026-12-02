class AppleStroe{
public static void main(String[] srd){

String products1 = "Gas Stove";
String products2 = "Blankets";
String products3 = "Bed Sheet";
String products4 = "Chair";
String products5 = "Curtain";
String products6 = "Clock";
String products7 = "Wire";
String products8 = "Carpets";
String products9 = "Pillow";
String products10 = "Tablse";
String products11 = "Fan";

String[] selectedItems = {products1,products10,products2,products3,products4};
Messho.AddToCart(selectedItems);
}

static void AddToCart(String[] list){
for(String items :list){
System.out.println("select products is :" + items);
}
}
}