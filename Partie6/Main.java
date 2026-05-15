package Partie6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Main {
	public static void main(String[] args) {

        ArrayList<Livre> livres = new ArrayList<>();

        livres.add(new Livre("1", "Java", "asaad", 2020));
        livres.add(new Livre("2", "Python", "mohamed", 2021));
        livres.add(new Livre("3", "C++", "rida", 2019));

        HashSet<String> categories = new HashSet<>();

        categories.add("Informatique");
        categories.add("Math");

        HashMap<String, String> emprunts = new HashMap<>();

        emprunts.put("Ahmed", "Java");

        for (Livre l : livres) {
            System.out.println(l);
        }

        for (Livre l : livres) {
            if (l.titre.equals("Java")) {
                System.out.println("Livr trouvé : " + l);
            }
        }

        for (int i = 0; i < livres.size(); i++) {
            if (livres.get(i).isbn.equals("2")) {
                livres.remove(i);
                break;
            }
        }

        System.out.println("Rapport final");

        System.out.println("Livres : " + livres.size());
        System.out.println(categories);
        System.out.println(emprunts);
    }

}
