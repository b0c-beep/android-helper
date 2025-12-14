package com.example.dam_test2_training3;


import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverter;
import androidx.room.TypeConverters;

@Database(entities = {Test.class}, version = 1, exportSchema = false)
@TypeConverters({DateConverter.class})
public abstract class TesteDB extends RoomDatabase {

    private static final String DB_NAME = "teste.db";
    private static TesteDB instance;


    public static synchronized TesteDB getInstance(Context context) {

        if (instance == null) {

            instance = Room.databaseBuilder(context, TesteDB.class, DB_NAME).allowMainThreadQueries().fallbackToDestructiveMigration().build();

        }
        return instance;
    }


    public abstract TesteDAO getTesteDAO();

}
