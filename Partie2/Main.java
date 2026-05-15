package Partie2;

import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        file.add(new Client(1, "asaad"));
        file.add(new Client(2, "eljaafary"));
        file.add(new Client(3, "ayoub"));

        System.out.println(file);

        Client premier = file.removeFirst();

        System.out.println("Cleint servi : " + premier);

        file.addLast(new Client(4, "karim"));

        System.out.println(file);

        System.out.println("Tete : " + file.getFirst());
    }
}