package it.unicam.universita.mdp2526;

public class Corso {
    private String name;
    private Professore docente;
    private Studente[]  listaStudenti;


    public Corso(String name,Professore docente,Studente[] listaStudenti){
        if(name==null|| docente==null||listaStudenti==null) throw new IllegalArgumentException("Questi campi non possono essere validi.");
        this.name=name;
        this.docente=docente;

    }
}
