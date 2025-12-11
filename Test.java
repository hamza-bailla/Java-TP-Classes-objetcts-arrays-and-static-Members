void main() {
    Article A1=new Article("Livre: ",170.0);
    Article A2=new Article("Cahier1: ",190.0);
    Article A3=new Article("Cahier2: ",160.0);
    Panier P1=new Panier(0);
    P1.AjouterArcticle(A1);
    P1.AjouterArcticle(A2);
    P1.AjouterArcticle(A3);
    System.out.println(P1.nbrArticles);
    P1.AfficherPanier();
    double T = P1.CalculTotale();
    System.out.println("Le prix totale est: "+T);

    //-------------------Utilisateur class-----------------------//
    Utilisateur u1 = new Utilisateur("asmae");
    Utilisateur u2 = new Utilisateur("Aya");
    Utilisateur u3 = new Utilisateur("fati");
    System.out.println("Nombre total d'utilisateurs crees : "+Utilisateur.getCompteurs());


}