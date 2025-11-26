public class Cercle extends FormeGeometrique {
    private double rayon;

    public Cercle(String couleur, double rayon) {
        super("Cercle", couleur);
        this.rayon = rayon;

    }

    public double getRayon() {
        return rayon;
    }

    @Override
    public double calculerPerimetre() {
        perimetre = Math.PI * (2 * rayon);
        return perimetre;
    }

    @Override
    public double calculerSurface() {
        surface = Math.PI * (rayon * rayon);

        return surface;
    }

}
