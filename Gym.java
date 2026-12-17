class Gym{

static void gymCart(){

System.out.println("below are the GYM CHART");
Gym.preWorkOut();
}

static void preWorkOut(){
System.out.println("preWorkOut");
warmUp();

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