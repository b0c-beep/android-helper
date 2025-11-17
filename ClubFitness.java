package com.example.BocMarioAdrian1085;

import java.io.Serializable;
import java.util.Date;

public class ClubFitness implements Serializable {

    private String nume;
    private boolean areAbonamentPremium;
    private Date dataDeschidere;
    private float pretAbonament;
    private int totalAparate;

    public ClubFitness(String nume, boolean areAbonamentPremium, Date dataDeschidere, float pretAbonament, int totalAparate) {
        this.nume = nume;
        this.areAbonamentPremium = areAbonamentPremium;
        this.dataDeschidere = dataDeschidere;
        this.pretAbonament = pretAbonament;
        this.totalAparate = totalAparate;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public boolean isAreAbonamentPremium() {
        return areAbonamentPremium;
    }

    public void setAreAbonamentPremium(boolean areAbonamentPremium) {
        this.areAbonamentPremium = areAbonamentPremium;
    }

    public Date getDataDeschidere() {
        return dataDeschidere;
    }

    public void setDataDeschidere(Date dataDeschidere) {
        this.dataDeschidere = dataDeschidere;
    }

    public float getPretAbonament() {
        return pretAbonament;
    }

    public void setPretAbonament(float pretAbonament) {
        this.pretAbonament = pretAbonament;
    }

    public int getTotalAparate() {
        return totalAparate;
    }

    public void setTotalAparate(int totalAparate) {
        this.totalAparate = totalAparate;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("ClubFitness{");
        sb.append("nume='").append(nume).append('\'');
        sb.append(", areAbonamentPremium=").append(areAbonamentPremium);
        sb.append(", dataDeschidere=").append(dataDeschidere);
        sb.append(", pretAbonament=").append(pretAbonament);
        sb.append(", totalAparate=").append(totalAparate);
        sb.append('}');
        return sb.toString();
    }
}
