package Partie1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        ArrayList<Etudiant> liste = new ArrayList<>();

        liste.add(new Etudiant(1, "asaad", 11));
        liste.add(new Etudiant(2, "mohamad", 19));
        liste.add(new Etudiant(3, "ayoub", 17));
        liste.add(new Etudiant(4, "eljaafary", 10));
        liste.add(new Etudiant(5, "Yassine", 14));

        for (Etudiant e : liste) {
            System.out.println(e);
        }

        for (Etudiant e : liste) {
            if (e.nom.equals("asaad")) {
                System.out.println("Trouve : " + e);
            }
        }

        for (int i = 0; i < liste.size(); i++) {
            if (liste.get(i).id == 3) {
                liste.remove(i);
                break;
            }
        }

        Collections.sort(liste, new Comparator<Etudiant>() {
            @Override
            public int compare(Etudiant e1, Etudiant e2) {
                return Double.compare(e1.moyenne, e2.moyenne);
            }
        });

        System.out.println("Apres tri :");

        for (Etudiant e : liste) {
            System.out.println(e);
        }

        Etudiant meilleur = liste.get(0);

        for (Etudiant e : liste) {
            if (e.moyenne > meilleur.moyenne) {
                meilleur = e;
            }
        }

        System.out.println("Melleure moynne : " + meilleur);
    }
}