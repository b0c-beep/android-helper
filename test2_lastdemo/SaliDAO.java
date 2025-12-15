package com.example.dam_test2_training4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface SaliDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Sala sala);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(List<Sala> sali);

    @Query("SELECT * FROM sali")
    List<Sala> getAll();

    @Delete
    void delete(Sala sala);

    @Query("DELETE FROM sali")
    void deleteAll();

    @Update
    void update(Sala sala);

    @Query("SELECT * FROM sali ORDER BY costAbonament DESC")
    List<Sala> getAllOrdered();

    @Query("SELECT * FROM sali WHERE numarAparate > 95")
    List<Sala> getAllCerinta();

}
