package app3.java.geometrie;

import java.awt.*;

public class Cercle extends Forme {
    protected int rayon;

    public Cercle(Point centre, Color couleur, int rayon) {
        super(centre, couleur);
        this.rayon = rayon;
    }

    public void translate(int dx, int dy) {
        super.translation(dx, dy);
    }

    @Override
    public String toString() {
        return "[ Cercle\n" +
                "\t[ centre de gravité : x=" + centre.x + ", y=" + centre.y + "]\n" +
                "\t[ rayon : " + rayon + "]\n" +
                "\t[ couleur : r=" + couleur.getRed() + ", g=" + couleur.getGreen() + ", b=" + couleur.getBlue() + "]\n" +
                "]";
    }
}
