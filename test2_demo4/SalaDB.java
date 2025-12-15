package com.example.dam_test2_training4;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;


@Database(entities = {Sala.class}, version = 1, exportSchema = false)
@TypeConverters({DateConverter.class})
public abstract class SalaDB extends RoomDatabase {

    private static final String DB_NAME = "sali.db";
    private static SalaDB instance;

    public static synchronized SalaDB getInstance(Context context) {
        if (instance == null) {

            instance = Room.databaseBuilder(context, SalaDB.class, DB_NAME).allowMainThreadQueries().fallbackToDestructiveMigration().build();

        }
        return instance;
    }

    public abstract SaliDAO getSaliDAO();

}
