public class Article {
    public String nom;
    public double prix;
    public Article(String NOM,double Prix){
        System.out.println("call constrector Article");
        this.nom=NOM;
        this.prix=Prix;
    }
    public String ToString(){
        return "Nom:  "+this.nom+"Prix: "+this.prix;
    }
}
