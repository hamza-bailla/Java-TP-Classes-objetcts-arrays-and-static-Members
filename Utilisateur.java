public class Utilisateur {
    private String nom;
    static int compteurUtilisateurs=0;
    public Utilisateur(String name){
        compteurUtilisateurs++;
        this.nom=name;
    }
    public static int getCompteurs(){
        return compteurUtilisateurs;
    }
}
