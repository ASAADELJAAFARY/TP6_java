package partie3;

import java.util.HashSet;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {

        HashSet<String> matieres = new HashSet<>();

        matieres.add("Java");
        matieres.add("lot");
        matieres.add("fr");
        matieres.add("ML");

        System.out.println(matieres);

        TreeSet<String> trie = new TreeSet<>(matieres);

        System.out.println(trie);
    }
}