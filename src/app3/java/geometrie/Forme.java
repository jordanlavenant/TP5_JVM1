package app3.java.geometrie;

import java.awt.*;

public abstract class Forme {
    protected Point centre;
    protected Color couleur;

    public Forme(Point centre, Color couleur) {
        this.centre = centre;
        this.couleur = couleur;
    }

    public void translation(int dx, int dy) {
        this.centre.translate(dx,dy);
    }
}

