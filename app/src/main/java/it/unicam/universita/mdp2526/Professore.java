package it.unicam.universita.mdp2526;

import java.lang.invoke.StringConcatFactory;

public class Professore {
    private String name;
    private String  surname;
    private String sector;


    public Professore(String name,String surname,String sector){
        if(name==null|| surname==null||sector==null) throw new IllegalArgumentException("Questi campi non possono essere validi.");
        this.name=name;
        this.surname=surname;
        this.sector=sector;
    }


}
