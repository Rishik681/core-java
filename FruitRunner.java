class FruitRunner{
    public static void main(String[] args){

        Fruit.FruitName();
        Fruit.FruitColor("Red");

        int price = Fruit.FruitPrice();
        System.out.println(price);

        String taste = Fruit.FruitTaste("Sweet");
        System.out.println(taste);
    }
}