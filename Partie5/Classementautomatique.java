package Partie5;

import java.util.TreeMap;

public class Classementautomatique {
	 public static void main(String[] args) {

	        TreeMap<Integer, String> liste = new TreeMap<>();

	        liste.put(101, "asaad");
	        liste.put(120, "ayoub");
	        liste.put(99, "Karim");
	        liste.put(150, "mohamed");

	        System.out.println(liste);

	        System.out.println("Premier : " + liste.firstEntry());

	        System.out.println("Derner : " + liste.lastEntry());

	        System.out.println(liste.tailMap(101));
	    }
	}

