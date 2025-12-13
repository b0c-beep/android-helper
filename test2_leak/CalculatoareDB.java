package com.example.dam_test2_training_leaked;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

@Database(entities = {Calculator.class}, version = 1, exportSchema = false)
@TypeConverters({DateConverter.class})
public abstract class CalculatoareDB extends RoomDatabase {

    public static final String DB_NAME = "calculatoare.db";
    public static CalculatoareDB instance;

    public static synchronized CalculatoareDB getInstance(Context context) {
        if(instance == null) {

            instance = Room.databaseBuilder(context.getApplicationContext(), CalculatoareDB.class, DB_NAME)
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();


        }
        return instance;
    }

    public abstract CalculatoareDAO getCalculatoareDAO();

}
