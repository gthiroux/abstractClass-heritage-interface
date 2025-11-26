public class Rectangle extends FormeGeometrique {
    double longueur;
    double largeur;

    public Rectangle(String couleur, double largeur, double longueur) {
        super("Rectangle",couleur);
        this.longueur = longueur;
        this.largeur = largeur;

    }

    public double getLongeur() {
        return longueur;
    }

    public double getLargeur() {
        return largeur;
    }

    @Override
    public double calculerSurface() {
        surface = largeur * longueur;
        return surface;
    }

    @Override
    public double calculerPerimetre() {
        perimetre = 2 * (longueur + largeur);
        return perimetre;
    }
}
