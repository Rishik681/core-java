class Fan{

public static void  main(String[] as){

String company = "usha";

Fan.checkTheCompany();
System.out.println("checking the brand of fan");
String brand = Fan.checkTheBrand();
Fan.checkTheBrand2(company);

String company1 = Fan.checkTpoCompany(company);
System.out.println(company1);
}
static void checkTheCompany(){
System.out.println("company");
}
static String checkTheBrand(){
System.out.println("tvs");
return "brand";
}
static void checkTheBrand2(String pin){
	System.out.println("pin");
}
static String checkTpoCompany(String to){
	System.out.println("to");
	return "tiues";
}

}