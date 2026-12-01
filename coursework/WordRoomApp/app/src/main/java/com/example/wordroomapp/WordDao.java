package com.example.wordroomapp;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface WordDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insert(Word word);

    @Query("DELETE FROM Word")
    void deleteAll();

    @Query("SELECT * FROM Word ORDER BY word COLLATE NOCASE ASC")
    LiveData<List<Word>> getAlphabetizedWords();
}