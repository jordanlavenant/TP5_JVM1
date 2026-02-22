package app3.java.geometrie;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FormesExtended extends ArrayList<Forme> {

    public FormesExtended(Forme... formes) {
        this.addAll(Arrays.asList(formes));
    }

    public FormesExtended(List<Forme> formes) {
        this.addAll(formes);
    }

    public void translation(int dx, int dy) {
        this.forEach((forme) -> {
            forme.translation(dx, dy);
        });
    }

    @Override
    public String toString() {
        String texte = "{\n";
        for (Forme forme : this) {
            texte += forme.toString() + "\n";
        }
        return texte + "}";
    }
}
