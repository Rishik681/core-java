class Pen {

    static void penInfo(String Brand) {
        System.out.println(Brand);
    }

    static void penInfo(String inkColourOne, String inkColourTwo) {
        System.out.println(inkColourOne);
        System.out.println(inkColourTwo);
    }

    static void penInfo(String inkColourThree, String penColor, int penWeight) {
        System.out.println(inkColourThree);
        System.out.println(penColor);
        System.out.println(penWeight);
    }

    static void penInfo(int price, char quality, boolean isCapped, boolean refillable) {
        System.out.println(price);
        System.out.println(quality);
        System.out.println(isCapped);
        System.out.println(refillable);
    }

    static void penInfo(String material, boolean warranty, int lengthCm, boolean extendable) {
        System.out.println(material);
        System.out.println(warranty);
        System.out.println(lengthCm);
        System.out.println(extendable);
    }
}
