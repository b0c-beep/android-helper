package com.example.BocMarioAdrian1085.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(tableName = "avioane")
public class Avion {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String producator;
    private String model;
    private Date dataProductie;
    private float greutate;
    private TipAvion tip;

    public Avion(int id, String producator, String model, Date dataProductie, float greutate, TipAvion tip) {
        this.id = id;
        this.producator = producator;
        this.model = model;
        this.dataProductie = dataProductie;
        this.greutate = greutate;
        this.tip = tip;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProducator() {
        return producator;
    }

    public void setProducator(String producator) {
        this.producator = producator;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Date getDataProductie() {
        return dataProductie;
    }

    public void setDataProductie(Date dataProductie) {
        this.dataProductie = dataProductie;
    }

    public float getGreutate() {
        return greutate;
    }

    public void setGreutate(float greutate) {
        this.greutate = greutate;
    }

    public TipAvion getTip() {
        return tip;
    }

    public void setTip(TipAvion tip) {
        this.tip = tip;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Avion{");
        sb.append("id=").append(id);
        sb.append(", companie='").append(producator).append('\'');
        sb.append(", model='").append(model).append('\'');
        sb.append(", dataProductie=").append(dataProductie);
        sb.append(", greutate=").append(greutate);
        sb.append(", tip=").append(tip);
        sb.append('}');
        return sb.toString();
    }
}
