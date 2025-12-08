package com.example.BocMarioAdrian1085.repos;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverter;
import androidx.room.TypeConverters;

import com.example.BocMarioAdrian1085.converters.DateConverter;
import com.example.BocMarioAdrian1085.converters.TipAvionConverter;
import com.example.BocMarioAdrian1085.interfaces.AvioaneDAO;
import com.example.BocMarioAdrian1085.models.Avion;

@Database(entities = {Avion.class}, version = 1, exportSchema = false)
@TypeConverters({DateConverter.class, TipAvionConverter.class})
public abstract class AvioaneDB extends RoomDatabase {

    public static final String DB_NAME = "avioane.db";
    public static AvioaneDB instance;

    public static synchronized AvioaneDB getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                                            AvioaneDB.class,
                                            DB_NAME)
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }

    public abstract AvioaneDAO getAvioaneDao();

}
