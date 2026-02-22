package app3.java.geometrie;

import java.awt.*;

public final class Carre extends Rectangle {
    public Carre(Point centre, Color couleur, int size) {
        super(centre, couleur, size, size);
    }

    @Override
    public String toString() {
        return "[ Carre\n" +
                "\t[ centre de gravité : x=" + centre.x + ", y=" + centre.y + "]\n" +
                "\t[ côté : " + largeur + "]\n" +
                "\t[ couleur : r=" + couleur.getRed() + ", g=" + couleur.getGreen() + ", b=" + couleur.getBlue() + "]\n" +
                "]";
    }
}
