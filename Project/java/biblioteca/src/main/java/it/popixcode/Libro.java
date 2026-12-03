package it.popixcode;

public class Libro implements Printed{
 Autore[] autori;
 CasaEditrice casaEditrice;
 int pagine;
 Tipologia tipologia;
 Media media;
 Stato stato;

    public Autore[] getAutori() {
        return autori;
    }

    public void setAutori(Autore[] autori) {
        this.autori = autori;
    }

    public CasaEditrice getCasaEditrice() {
        return casaEditrice;
    }

    public void setCasaEditrice(CasaEditrice casaEditrice) {
        this.casaEditrice = casaEditrice;
    }

    public int getPagine() {
        return pagine;
    }

    public void setPagine(int pagine) {
        this.pagine = pagine;
    }

    public Tipologia getTipologia() {
        return tipologia;
    }

    public void setTipologia(Tipologia tipologia) {
        this.tipologia = tipologia;
    }

    public Media getMedia() {
        return media;
    }

    public void setMedia(Media media) {
        this.media = media;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }
}
