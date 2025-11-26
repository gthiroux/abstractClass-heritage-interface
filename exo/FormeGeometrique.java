import java.util.Scanner;

public abstract class FormeGeometrique implements Forme {
    protected String nom;
    protected String couleur;
    public double surface;
    public double perimetre;
    public static Scanner scan = new Scanner(System.in);

    public FormeGeometrique(String name ,String couleur) {
        this.nom = name;
        this.couleur = couleur;
    }

    public void afficherInfos() {
        System.out.println(nom);
        System.out.println(couleur);
        System.out.println(calculerPerimetre());
        System.out.println(calculerSurface());

    }

    @Override
    public abstract double calculerSurface();

    @Override
    public abstract double calculerPerimetre();

}
