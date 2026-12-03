package it.popixcode;

public class Autore implements Person{
    String Name;
    String Cognome;

    public Autore(String name, String cognome) {
        Name = name;
        Cognome = cognome;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getCognome() {
        return Cognome;
    }

    public void setCognome(String cognome) {
        Cognome = cognome;
    }
}
