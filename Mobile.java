class Mobile{

static String brand = "Samsung";
    static String model = "S25";
    static int ram = 12;
    static int storage = 256;
    static String network = "5G";
	
	
	static void powerOn() {
    System.out.println("Mobile is ON");
}

static void call() {
    System.out.println("Calling");
}

static void charge() {
    System.out.println("Mobile is charging");
}

static void takePhoto() {
    System.out.println("Photo taken");
}

static void powerOff() {
    System.out.println("Mobile is OFF");
}


public static void main(String[] args){

String color = "Blue";
        int price = 70000;
        double screenSize = 6.5;
        int battery = 5000;
        boolean waterproof = true;


System.out.println("brand is :" + Samsung.brand);
System.out.println("model is :" + Mobile.model);
System.out.println("ram is :" + Mobile.ram);
System.out.println("color is :" + color);
System.out.println("storage is :" + Mobile.storage);
System.out.println("price is :" + price);
System.out.println("networkis :" + Mobile.network);
System.out.println("screenSize is :" + screenSize);
System.out.println("battery is :" + battery);
System.out.println("waterproof is :" + waterproof);


}



}