package com.example.dam_test2_training;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.ArrayList;
import java.util.List;

@Dao
public interface MasinaDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Masina masina);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ArrayList<Masina> masina);

    @Delete
    void delete(Masina masina);

    @Update
    void update(Masina masina);

    @Query("DELETE FROM masini")
    void deleteAll();

    @Query("SELECT * FROM masini")
    List<Masina> getAll();

}
