package com.example.wordroomapp;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class WordRepository {

    private final WordDao mWordDao;
    private final LiveData<List<Word>> mAllWords;

    WordRepository(Application application) {

        WordRoomDatabase db =
                WordRoomDatabase.getDatabase(application);

        mWordDao = db.wordDao();
        mAllWords = mWordDao.getAlphabetizedWords();
    }

    LiveData<List<Word>> getAllWords() {

        return mAllWords;
    }

    void insert(Word word) {

        WordRoomDatabase.databaseWriteExecutor.execute(
                () -> mWordDao.insert(word));
    }
}