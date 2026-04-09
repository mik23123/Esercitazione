package it.unicam.universita.mdp2526;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Commissione implements Valutatore{
    private String nome;
    protected    List<Professore> professores    ;
    public Commissione(String nome,List<Professore> professors){
        this.nome=nome;
        this.professores= new ArrayList<Professore>(professors);
    }


    public int getSize(){
        return professores.size();
    }

    @Override
    public int assegnaVoto(Studente studente){
    int somma=0 ;
    Iterator<Professore> iterator = professores.iterator();
        while (iterator.hasNext()){
           somma= somma+ iterator.next().assegnaVoto(studente);
    }
        return somma/getSize();


}
}