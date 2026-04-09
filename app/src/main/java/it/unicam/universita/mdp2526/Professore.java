package it.unicam.universita.mdp2526;

import java.lang.invoke.StringConcatFactory;
import java.util.Random;

public class Professore extends Persona implements Valutatore{

    private String sector;


    public Professore(String name,String surname,String dataDiNascita,int eta,String sector){
        if(name==null|| surname==null||sector==null) throw new IllegalArgumentException("Questi campi non possono essere validi.");
        super(name,surname,dataDiNascita,eta);
        this.sector=sector;
    }
public void getNomeCompleto(){
        System.out.println(this.getNome()+this.getCognome());// qui bisogna usare i metodi getter e setter almeno che io non modifichi i campi nella classe con protected
    }
    @Override
    public int assegnaVoto(Studente studente ){
        Random random = null;
        int voto= random.nextInt(31);
        return voto;
    }

}
