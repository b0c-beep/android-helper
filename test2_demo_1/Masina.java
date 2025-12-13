package com.example.dam_test2_training;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "masini")
public class Masina implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String model;
    private String producator;
    private Date dataLansare;
    private float pret;
    private boolean esteElectrica;

    public Masina() {
    }

    public Masina(int id, String model, String producator, Date dataLansare, float pret, boolean esteElectrica) {
        this.id = id;
        this.model = model;
        this.producator = producator;
        this.dataLansare = dataLansare;
        this.pret = pret;
        this.esteElectrica = esteElectrica;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getProducator() {
        return producator;
    }

    public void setProducator(String producator) {
        this.producator = producator;
    }

    public Date getDataLansare() {
        return dataLansare;
    }

    public void setDataLansare(Date dataLansare) {
        this.dataLansare = dataLansare;
    }

    public float getPret() {
        return pret;
    }

    public void setPret(float pret) {
        this.pret = pret;
    }

    public boolean isEsteElectrica() {
        return esteElectrica;
    }

    public void setEsteElectrica(boolean esteElectrica) {
        this.esteElectrica = esteElectrica;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Masina{");
        sb.append("id=").append(id);
        sb.append(", model='").append(model).append('\'');
        sb.append(", producator='").append(producator).append('\'');
        sb.append(", dataLansare=").append(dataLansare);
        sb.append(", pret=").append(pret);
        sb.append(", esteElectrica=").append(esteElectrica);
        sb.append('}');
        return sb.toString();
    }
}
