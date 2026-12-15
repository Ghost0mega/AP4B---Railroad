package fr.utbm.ap4b.board;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Plateau {
    private final Map<String, Lieu> lieux = new LinkedHashMap<>();
    private final List<Ligne> lignes = new ArrayList<>();

    public void ajouterLieu(Lieu lieu) {
        lieux.put(lieu.getId(), lieu);
    }

    public void ajouterLigne(Ligne ligne) {
        lignes.add(ligne);
    }

    public Lieu getLieu(String id) {
        return lieux.get(id);
    }

    public List<Lieu> getLieux() {
        return List.copyOf(lieux.values());
    }

    public List<Ligne> getLignes() {
        return Collections.unmodifiableList(lignes);
    }

    public List<Ligne> getLignesLibres() {
        return lignes.stream().filter(Ligne::estLibre).toList();
    }
}