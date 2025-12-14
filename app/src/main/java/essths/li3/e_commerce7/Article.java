package essths.li3.e_commerce7;

public class Article {

    private int id_article;
    private String titre;
    private double prix;
    private String etat;
    private String imagePath;
    private int imageResId;   // pour l'image drawable

    public Article() {}

    public Article(String titre, double prix, String etat) {
        this.titre = titre;
        this.prix = prix;
        this.etat = etat;
    }

    public int getId_article() {
        return id_article;
    }

    public void setId_article(int id_article) {
        this.id_article = id_article;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}
