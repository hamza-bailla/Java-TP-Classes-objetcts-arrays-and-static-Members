import java.net.StandardSocketOptions;

public class Panier {
    private Article[] objects;
    public int nbrArticles;
    public Panier(int nbrArt){
        System.out.println("call constrector Panier");
        this.nbrArticles=nbrArt;
        this.objects=new Article[8];
    }
    public void AjouterArcticle(Article Artc){
        if(this.nbrArticles<=5){
            this.objects[nbrArticles++]=Artc;



        }
        else{
            //System.out.println("Impossible d'ajouter un Article!!");
        }

    }
    public double CalculTotale(){
        double total=0.0;
        for( int i=0;i<objects.length;i++){
            if(this.objects[i]!= null){
                total+=objects[i].prix;
            } else {
                // Optional: Handle the null case if necessary
                //System.out.println("Item position " + i + " is NULL.");
            }


        }
        return total;
    }
    public void AfficherPanier(){
        for (int i=0;i<objects.length;i++){
            if (this.objects[i] != null) {
                System.out.println(this.objects[i].ToString());
            } else {
                // Optional: Handle the null case if necessary
                //System.out.println("Item position " + i + " is empty/null.");
            }

        }
    }

}