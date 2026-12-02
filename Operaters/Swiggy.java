class Swiggy{

static int checkTheFood(String foodName){
System.out.println(foodName);

if(foodName == "masalaaDosa"){
System.out.println("masalaDosa is available");
return 98;
}else if(foodName == "pannerDosa"){
System.out.println("pannerDosa is available");
return 56;
}else if(foodName == "setDosa"){
System.out.println("setDosa is available");
return 35;
}else{
System.out.println("search is not found");
return 0;
}



}


}