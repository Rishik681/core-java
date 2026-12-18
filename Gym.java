class Gym{

static void gymCart(){

System.out.println("below are the GYM CHART");
Gym.preWorkOut();



}

static void preWorkOut(){
	
System.out.println("-----------preWorkOut--------------");
System.out.println("powder and coffe");
boostQuantity(10,10);
warmUp();

}

static void boostQuantity(int powder ,int coffe){
	System.out.println("need to take pre workout powder of : "+ powder +"gm and also take coffine of :"+ coffe+"gm");
	
}

static void warmUp(){
System.out.println("warmUp");
workOut();

}

static void workOut(){
System.out.println("WorkOut");
postWorkOut();


}
static void postWorkOut(){
System.out.println("PostWorkOut");

}



}