package com.example.dam_test2_training_leaked;

import androidx.room.TypeConverter;

import java.util.Date;

public class DateConverter {

    @TypeConverter
    public static Date fromTimestamp(Long val) {
        return val == null ? null : new Date(val);
    }

    @TypeConverter
    public static Long longFromDate(Date date) {
        return date == null ? null : date.getTime();
    }

}
