package it.popixcode;

public class Serie {

    private String serie;
    private int numeroVolumi;

    public Serie(String serie, int numeroVolumi) {
        this.serie = serie;
        this.numeroVolumi = numeroVolumi;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public int getNumeroVolumi() {
        return numeroVolumi;
    }

    public void setNumeroVolumi(int numeroVolumi) {
        this.numeroVolumi = numeroVolumi;
    }
}
