package it.popixcode;

import java.util.Date;

public class Libro {

    private String nome;
    private Autore[] autori;
    private CasaEdittrice casaEdittrice;
    private Supporto supporto;
    private int numeroPagine;
    private Stato stato;
    private Date dataAcquisto;
    private Date dataFine;
    private Serie serie;
    private int numeroSerie;
    private BookClub bookclub;
    private Sfida sfida;
    private Tipologia tipologia;

    public Libro(String nome, Autore[] autori, CasaEdittrice casaEdittrice, int numeroPagine, Supporto supporto) {
        this.nome = nome;
        this.autori = autori;
        this.casaEdittrice = casaEdittrice;
        this.numeroPagine = numeroPagine;
        this.supporto = supporto;
        this.stato = Stato.TSUNDOKU;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Autore[] getAutori() {
        return autori;
    }

    public void setAutori(Autore[] autori) {
        this.autori = autori;
    }

    public CasaEdittrice getCasaEdittrice() {
        return casaEdittrice;
    }

    public void setCasaEdittrice(CasaEdittrice casaEdittrice) {
        this.casaEdittrice = casaEdittrice;
    }

    public Supporto getSupporto() {
        return supporto;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }

    public void setSupporto(Supporto supporto) {
        this.supporto = supporto;
    }

    public int getNumeroPagine() {
        return numeroPagine;
    }

    public void setNumeroPagine(int numeroPagine) {
        this.numeroPagine = numeroPagine;
    }

    public Date getDataAcquisto() {
        return dataAcquisto;
    }

    public void setDataAcquisto(Date dataAcquisto) {
        this.dataAcquisto = dataAcquisto;
    }

    public Date getDataFine() {
        return dataFine;
    }

    public void setDataFine(Date dataFine) {
        this.dataFine = dataFine;
    }

    public Serie getSerie() {
        return serie;
    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public BookClub getBookclub() {
        return bookclub;
    }

    public void setBookclub(BookClub bookclub) {
        this.bookclub = bookclub;
    }

    public Sfida getSfida() {
        return sfida;
    }

    public void setSfida(Sfida sfida) {
        this.sfida = sfida;
    }

    public Tipologia getTipologia() {
        return tipologia;
    }

    public void setTipologia(Tipologia tipologia) {
        this.tipologia = tipologia;
    }
}
