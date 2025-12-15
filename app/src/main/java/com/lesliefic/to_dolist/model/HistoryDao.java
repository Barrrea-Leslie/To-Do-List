package com.lesliefic.to_dolist.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface HistoryDao {

    @Query("SELECT * FROM history ORDER BY created_at DESC")
    List<History> getAllHistory();

    @Insert
    void insert(History history);

    @Query("SELECT * FROM history WHERE `action` = :action ORDER BY created_at DESC")
    List<History> getAllHistoryByAction(String action);


    @Query("SELECT * FROM history WHERE date(created_at) = :date ORDER BY created_at DESC")
    List<History> getHistoryByDate(String date);


}
