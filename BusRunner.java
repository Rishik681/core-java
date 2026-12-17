class BusRunner{

    public static void main(String[] args){

        Bus.BusName();

        Bus.BusColor("Red");

        int number = Bus.BusNumber();
        System.out.println(number);

        String destination = Bus.BusDestination("Bangalore");
        System.out.println(destination);
    }
}