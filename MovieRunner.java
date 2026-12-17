class MovieRunner{

    public static void main(String[] args){

        Movie.MovieName();

        Movie.MovieActor("Allu Arjun");

        int price = Movie.MoviePrice();
        System.out.println(price);

        String language = Movie.MovieLanguage("Telugu");
        System.out.println(language);
    }
}