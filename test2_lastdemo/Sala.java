package com.example.dam_test2_training4;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "sali")
public class Sala implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String nume;
    private int numarAparate;
    private float costAbonament;
    private Date dataDeschidere;
    private String strada;

    public Sala() {
    }

    public Sala(String nume, int numarAparate, float costAbonament, Date dataDeschidere, String strada) {
        this.nume = nume;
        this.numarAparate = numarAparate;
        this.costAbonament = costAbonament;
        this.dataDeschidere = dataDeschidere;
        this.strada = strada;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public int getNumarAparate() {
        return numarAparate;
    }

    public void setNumarAparate(int numarAparate) {
        this.numarAparate = numarAparate;
    }

    public float getCostAbonament() {
        return costAbonament;
    }

    public void setCostAbonament(float costAbonament) {
        this.costAbonament = costAbonament;
    }

    public Date getDataDeschidere() {
        return dataDeschidere;
    }

    public void setDataDeschidere(Date dataDeschidere) {
        this.dataDeschidere = dataDeschidere;
    }

    public String getStrada() {
        return strada;
    }

    public void setStrada(String strada) {
        this.strada = strada;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Sala{");
        sb.append("nume='").append(nume).append('\'');
        sb.append(", numarAparate=").append(numarAparate);
        sb.append(", costAbonament=").append(costAbonament);
        sb.append(", dataDeschidere=").append(dataDeschidere);
        sb.append(", strada='").append(strada).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
