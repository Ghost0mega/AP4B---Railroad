package fr.utbm.ap4b.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.utbm.ap4b.model.Couleur;
import fr.utbm.ap4b.model.Lieu;
import fr.utbm.ap4b.model.Ligne;
import fr.utbm.ap4b.model.Plateau;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class PlateauLoader {

    private static class PlateauJson {
        public List<Lieu> lieux;
        public List<LigneJson> lignes;
    }

    private static class LigneJson {
        public String id;
        public String de;
        public String vers;
        public int longueur;
        public Couleur couleur;
    }

    public static Plateau chargerDepuisRessource(String cheminRessource) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = PlateauLoader.class.getResourceAsStream(cheminRessource)) {
            if (is == null) {
                throw new IOException("Fichier introuvable : " + cheminRessource);
            }
            PlateauJson data = mapper.readValue(is, PlateauJson.class);
            Plateau plateau = new Plateau();

            for (Lieu lieu : data.lieux) {
                plateau.ajouterLieu(lieu);
            }

            for (LigneJson lj : data.lignes) {
                Lieu depart = plateau.getLieu(lj.de);
                Lieu arrivee = plateau.getLieu(lj.vers);
                if (depart == null || arrivee == null) {
                    throw new IllegalArgumentException("Lieu inconnu sur la ligne " + lj.id);
                }
                plateau.ajouterLigne(new Ligne(lj.id, depart, arrivee, lj.longueur, lj.couleur));
            }

            return plateau;
        }
    }
}