package it.popixcode;

import java.util.Date;

public class Lettura {
    private Date dataInizio;
    private Date dataFine;
    private Stato stato;
    private Libro libro;

    public Lettura(Date dataInizio, Stato stato, Libro libro) {
        this.dataInizio = dataInizio;
        this.stato = stato;
        this.libro = libro;
    }

    public Date getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(Date dataInizio) {
        this.dataInizio = dataInizio;
    }

    public Date getDataFine() {
        return dataFine;
    }

    public void setDataFine(Date dataFine) {
        this.dataFine = dataFine;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

}
