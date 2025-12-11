public class Voiture {
    private  String marque;
    private  String modele;
    private  int annee;
    public Voiture(String marque,String modele,int anne){
        this.marque = marque;
        this.modele = modele;
        //this.annee = annee;
        annee=anne;

    }
    public String GETmarque(){
        return marque;
    }
    public void SETmarque(String marc){
        this.marque = marc;
    }
    public String GETmodele(){
        return modele;
    }
    public void SETmodele(String mode){
        this.modele = mode;
    }
    public int GETannee(){
        return annee;
    }
    public void SETannee(int Annee){
        this.annee = Annee;
    }
    public void AfficherDetails(){
        System.out.println("Marque: " + marque +"\nModele: "+modele+"\nAnnee: "+annee);

    }
//    public void sayHello() {
//        System.out.println("Hello Java");
//    }
}
