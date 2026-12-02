class Zomato{

static int checkTheItem(String productName){
System.out.println(productName);

if(productName == "vegBiriyani"){
System.out.println("yes it is available");
return 99;
}else if(productName == "chickenBiriyani"){
System.out.println("yes it is available");
return 25;
}else{
System.out.println("it is not available");
return 0;
}
}


}