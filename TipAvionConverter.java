package com.example.BocMarioAdrian1085.converters;

import androidx.room.TypeConverter;

import com.example.BocMarioAdrian1085.models.TipAvion;

public class TipAvionConverter {

    @TypeConverter
    public static String fromTipAvion(TipAvion tip) {
        return tip == null ? null : tip.name();
    }

    @TypeConverter
    public static TipAvion toTipAvion(String tip) {
        return tip == null ? null : TipAvion.valueOf(tip);
    }

}
