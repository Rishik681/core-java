class TrafficRunner{

public static void main(String [] args){

Traffic.CheckSignal();
Traffic.CheckSignall("red");


int fine = Traffic.TheFine();
System.out.println(fine);

String light = Traffic.CheckTheTraffic("green");
System.out.println(light);

}


}