package com.example.BocMarioAdrian1085.interfaces;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.BocMarioAdrian1085.models.Avion;

import java.util.List;

@Dao
public interface AvioaneDAO {

    @Insert
    void insert(Avion avion);

    @Insert
    void insert(List<Avion> avioane);

    @Query("SELECT * FROM avioane")
    List<Avion> getAll();

    @Query("DELETE FROM avioane")
    void deleteAll();

    @Delete
    void delete(Avion avion);

    @Update
    void update(Avion avion);

}
