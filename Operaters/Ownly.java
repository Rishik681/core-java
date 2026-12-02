class Ownly{

static int checkTheItem(String 	foodName){
System.out.println(foodName);

if(foodName == "idly"){
System.out.println("it is available");
return 87;
}else if(foodName == "masalaid"){
System.out.println("it is available");
return 99;
}else{
System.out.println("it is not available");
return 0;
}
}

}