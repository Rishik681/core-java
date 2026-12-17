class AnimalRunner{
    public static void main(String[] args){

        Animal.AnimalName();
        Animal.AnimalColor("Golden");

        int legs = Animal.AnimalLegs();
        System.out.println(legs);

        String sound = Animal.AnimalSound("Roar");
        System.out.println(sound);
    }
}