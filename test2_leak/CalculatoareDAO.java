package com.example.dam_test2_training_leaked;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CalculatoareDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Calculator calc);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(List<Calculator> calc);

    @Query("SELECT * FROM calculatoare")
    List<Calculator> getAll();

    @Delete
    void delete(Calculator calc);

    @Query("DELETE FROM calculatoare")
    void deleteAll();

    @Update
    void update(Calculator calc);

    @Query("SELECT * FROM calculatoare WHERE frecventaProcesor > :frecv")
    List<Calculator> getAllGoodProcessors(float frecv);

    @Query("SELECT * FROM calculatoare ORDER BY frecventaProcesor DESC")
    List<Calculator> getAllOrdered();

}
