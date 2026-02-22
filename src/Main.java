import app3.java.geometrie.*;
import app3.java.geometrie.Rectangle;

import java.awt.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(1, 2);
        Color c1 = new Color(100, 100, 100);

        Cercle circle1 = new Cercle(p1, c1, 10);
        Cercle circle2 = new Cercle(p1, c1, 20);
        Rectangle rect = new Rectangle(p1, c1, 5, 10);
        Carre square = new Carre(p1, c1, 8);

//        FormesExtended formes2 = new FormesExtended(circle, rect, square);
        FormesGeneric<Cercle> formes3 = new FormesGeneric(circle1, circle2);

        System.out.println(formes3.toString());
    }
}