package it.unicam.universita.mdp2526;

public class Persona {
    private  String nome;
    private String cognome;
    private String dataDiNascita;
    private int eta;

    public Persona(String nome,String cognome,String dataDiNascita,int eta){
        if(nome==null||cognome==null||dataDiNascita==null||eta<0) throw new IllegalArgumentException("i dati non possono essere nulli");
        this.nome=nome;
        this.cognome=cognome;
        this.dataDiNascita=dataDiNascita;
        this.eta=eta;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getDataDiNascita() {
        return dataDiNascita;
    }

    public void setDataDiNascita(String dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }
}
