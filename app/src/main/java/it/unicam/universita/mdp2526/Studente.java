package it.unicam.universita.mdp2526;

public class Studente {
    String name;
    String surname;
    String serialNummber;
    public Studente(String name,String surname,String serialNummber){
        if(name==null|| surname==null||serialNummber==null) throw new IllegalArgumentException("Questi campi non possono essere validi.");
        this.name=name;
        this.surname=surname;
        this.serialNummber=serialNummber;

    }
}
