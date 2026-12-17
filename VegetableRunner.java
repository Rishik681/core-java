class VegetableRunner{

    public static void main(String[] args){

        Vegetable.VegetableName();

        Vegetable.VegetableColor("Orange");

        int price = Vegetable.VegetablePrice();
        System.out.println(price);

        String taste = Vegetable.VegetableTaste("Sweet");
        System.out.println(taste);
    }
}