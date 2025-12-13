package com.example.dam_test2_training;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

@Database(entities = {Masina.class}, version = 1, exportSchema = false)
@TypeConverters({DateConverter.class})
public abstract class MasiniDB extends RoomDatabase {

    public static final String DB_NAME = "masini.db";
    public static MasiniDB instance;

    public static synchronized MasiniDB getInstance(Context context) {
        if(instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    MasiniDB.class,
                    DB_NAME)
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }

    public abstract MasinaDAO getMasinaDAO();

}
