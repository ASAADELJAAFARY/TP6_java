package Partie4;

import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        HashMap<String, Double> notes = new HashMap<>();

        notes.put("asaad", 12.0);
        notes.put("ayoub", 16.5);
        notes.put("karim", 18.0);

        System.out.println(notes);

        System.out.println(notes.get("ayoub"));

        notes.put("asaad", 14.0);

        notes.remove("karim");

        double somme = 0;

        for (double n : notes.values()) {
            somme += n;
        }

        double moyenne = somme / notes.size();

        System.out.println("Moyenne : " + moyenne);
    }
}