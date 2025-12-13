package com.example.dam_test2_training_leaked;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "calculatoare")
public class Calculator implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String producator;
    private String model;
    private boolean placaIntegrata;
    private float frecventaProcesor;
    private Date dataCumparare;

    public Calculator() {
    }

    public Calculator(String producator, String model, boolean placaIntegrata, float frecventaProcesor, Date dataCumparare) {
        this.producator = producator;
        this.model = model;
        this.placaIntegrata = placaIntegrata;
        this.frecventaProcesor = frecventaProcesor;
        this.dataCumparare = dataCumparare;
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

    public boolean isPlacaIntegrata() {
        return placaIntegrata;
    }

    public void setPlacaIntegrata(boolean placaIntegrata) {
        this.placaIntegrata = placaIntegrata;
    }

    public float getFrecventaProcesor() {
        return frecventaProcesor;
    }

    public void setFrecventaProcesor(float frecventaProcesor) {
        this.frecventaProcesor = frecventaProcesor;
    }

    public Date getDataCumparare() {
        return dataCumparare;
    }

    public void setDataCumparare(Date dataCumparare) {
        this.dataCumparare = dataCumparare;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Calculator{");
        sb.append("producator='").append(producator).append('\'');
        sb.append(", model='").append(model).append('\'');
        sb.append(", placaIntegrata=").append(placaIntegrata);
        sb.append(", frecventaProcesor=").append(frecventaProcesor);
        sb.append(", dataCumparare=").append(dataCumparare);
        sb.append('}');
        return sb.toString();
    }
}
