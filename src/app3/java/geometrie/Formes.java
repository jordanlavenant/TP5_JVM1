package app3.java.geometrie;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Formes {
    private List<Forme> formes;

    public Formes(List<Forme> formes) {
        this.formes = formes;
    }

    public Formes(Forme... formes) {
        this.formes = Arrays.asList(formes);
    }

    public Formes() {
        this.formes = new ArrayList<>();
    }

    public List<Forme> getFormes() {
        return this.formes;
    }

    public void add(Forme forme) {
        formes.add(forme);
    }

    public void remove(int index) {
        try {
            formes.remove(index);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("index out of bounds");
        }
    }

    @Override
    public String toString() {
        String texte = "{\n";
        for (Forme forme : formes) {
            texte += forme.toString() + "\n";
        }
        return texte + "}";
    }
}
