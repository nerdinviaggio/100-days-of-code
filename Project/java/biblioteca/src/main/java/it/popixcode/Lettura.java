package it.popixcode;

import java.time.LocalDate;
import java.util.Date;

public class Lettura {
    Utente utente;
    Libro libro;
    LocalDate dataInizio;
    LocalDate dataFine;
    Stato stato;

    public Utente getUtente() {
        return utente;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    public void setDataFine(LocalDate dataFine) {
        this.dataFine = dataFine;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }

    public void iniziaLettura() {
        if (stato == Stato.LETTO) {
            System.out.println("Errore libro già letto");
        } else {
            setStato(Stato.IN_LETTURA);
            setDataInizio(LocalDate.now());
        }
    }

    public void libroFinito(){
        if(stato != Stato.IN_LETTURA)
            return;
        setStato(Stato.LETTO);
        setDataFine(LocalDate.now());
        libro.setStato(Stato.LETTO);
    }
}
