package it.unicam.universita.mdp2526;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {

        Studente stud = new Studente("michele","grillo","13/04/2025",23,"130479");

// Creazione di una lista di Professori
        List<Professore> listaProfessori = new ArrayList<>();

        // Istanza e aggiunta di vari professori
        listaProfessori.add(new Professore("Mario", "Rossi", "01/05/1970", 54, "Informatica"));
        listaProfessori.add(new Professore("Elena", "Bianchi", "12/11/1982", 41, "Matematica"));
        listaProfessori.add(new Professore("Roberto", "Verdi", "23/03/1965", 59, "Fisica"));
        listaProfessori.add(new Professore("Giulia", "Neri", "15/08/1978", 45, "Ingegneria"));
        Valutatore commisione = new Commissione("Macerata",listaProfessori);

        System.out.println(commisione.assegnaVoto(stud));
    }
}
