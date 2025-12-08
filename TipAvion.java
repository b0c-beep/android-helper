package com.example.BocMarioAdrian1085.models;

import androidx.annotation.NonNull;

public enum TipAvion {
    AVION_CU_REACTIE, AVION_CU_ELICE, AVION_CU_TURBOPROPULSOR;


    @NonNull
    @Override
    public String toString() {
        switch(this) {
            case AVION_CU_ELICE:
                return "Elice";
            case AVION_CU_REACTIE:
                return "Reactie";
            case AVION_CU_TURBOPROPULSOR:
                return "Propulsor";
            default:
                return this.name();
        }
    }
}
