package app3.java.geometrie;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FormesGeneric<T extends Forme> extends ArrayList<T> {

    public FormesGeneric(T... formes) {
        this.addAll(Arrays.asList(formes));
    }

    public FormesGeneric(List<T> formes) {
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
        for (T forme : this) {
            texte += forme.toString() + "\n";
        }
        return texte + "}";
    }
}
