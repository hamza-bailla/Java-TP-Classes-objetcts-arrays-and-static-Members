void main() {
    Voiture v1=new Voiture("Peugeot","208",2021);
    Voiture v2=new Voiture("Volkswagen","Golf",2019);
    v1.AfficherDetails();
    v2.AfficherDetails();
    v2.SETannee(2020);


    System.out.println(v2.GETmodele());
    v2.AfficherDetails();

}