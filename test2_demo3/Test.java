package com.example.dam_test2_training3;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "teste")
public class Test implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String materie;
    private int nrExercitii;
    private Date dataTest;
    private float medie;
    private String profesor;

    public Test() {
    }

    public Test(String materie, int nrExercitii, Date dataTest, float medie, String profesor) {
        this.materie = materie;
        this.nrExercitii = nrExercitii;
        this.dataTest = dataTest;
        this.medie = medie;
        this.profesor = profesor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaterie() {
        return materie;
    }

    public void setMaterie(String materie) {
        this.materie = materie;
    }

    public int getNrExercitii() {
        return nrExercitii;
    }

    public void setNrExercitii(int nrExercitii) {
        this.nrExercitii = nrExercitii;
    }

    public Date getDataTest() {
        return dataTest;
    }

    public void setDataTest(Date dataTest) {
        this.dataTest = dataTest;
    }

    public float getMedie() {
        return medie;
    }

    public void setMedie(float medie) {
        this.medie = medie;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Test{");
        sb.append("materie='").append(materie).append('\'');
        sb.append(", nrExercitii=").append(nrExercitii);
        sb.append(", dataTest=").append(dataTest);
        sb.append(", medie=").append(medie);
        sb.append(", profesor='").append(profesor).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
