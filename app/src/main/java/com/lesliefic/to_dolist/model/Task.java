package com.lesliefic.to_dolist.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity (tableName = "tasks")
public class Task {

    @PrimaryKey (autoGenerate = true)
    public int id;

    @ColumnInfo (name = "task_title")
    public String task_title;

    @ColumnInfo (name = "task_description")
    public String task_description;

    @ColumnInfo(name = "created_at", defaultValue = "CURRENT_TIMESTAMP")
    public String created_at;

    @ColumnInfo (name = "is_completed")
    public Boolean is_completed;



}
