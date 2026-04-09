package it.unicam.universita.mdp2526;

public class Studente extends Persona {

    String serialNummber;
    public Studente(String name,String surname,String dataDinascita,int eta,String serialNummber){
        if(name==null|| surname==null||serialNummber==null) throw new IllegalArgumentException("Questi campi non possono essere validi.");
        super(name,surname,dataDinascita,eta);

        this.serialNummber=serialNummber;

    }
}
