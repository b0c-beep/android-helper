package com.example.dam_test2_training3;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TesteDAO {

    @Insert
    void insert(Test test);

    @Insert
    void insert(List<Test> teste);

    @Query("SELECT * FROM teste")
    List<Test> getAll();

    @Delete
    void delete(Test test);

    @Query("DELETE FROM teste")
    void deleteAll();

    @Update
    void update(Test test);

    @Query("SELECT * FROM teste ORDER BY medie DESC")
    List<Test> getAllOrdered();

    @Query("SELECT * FROM teste WHERE medie > :m")
    List<Test> getAllMedie(float m);

}
