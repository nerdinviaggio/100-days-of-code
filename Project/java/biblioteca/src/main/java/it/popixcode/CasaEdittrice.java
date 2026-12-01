package it.popixcode;

public class CasaEdittrice implements Azienda{

    private String name;

    CasaEdittrice(String name){
        setName(name);
    }
    @Override
    public String getName() {
        return name;
    }

    public void setName(String name){
        name=this.name;
    }
}
