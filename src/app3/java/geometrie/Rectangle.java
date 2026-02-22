package app3.java.geometrie;

import java.awt.*;

public class Rectangle extends Forme {
    protected int largeur;
    protected int hauteur;

    public Rectangle(Point centre, Color couleur, int largeur, int hauteur) {
        super(centre, couleur);
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    public void translation(int dx, int dy) {
        super.translation(dx, dy);
    }

    @Override
    public String toString() {
        return "[ Rectangle\n" +
                "\t[ centre de gravité : x=" + centre.x + ", y=" + centre.y + "]\n" +
                "\t[ largeur : " + largeur + "]\n" +
                "\t[ hauteur : " + hauteur + "]\n" +
                "\t[ couleur : r=" + couleur.getRed() + ", g=" + couleur.getGreen() + ", b=" + couleur.getBlue() + "]\n" +
                "]";
    }
}
