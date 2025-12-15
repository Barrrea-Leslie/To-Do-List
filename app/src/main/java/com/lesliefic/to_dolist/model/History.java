package com.lesliefic.to_dolist.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity (tableName = "history")
public class History {

    @PrimaryKey (autoGenerate = true)
    public int id;

    @ColumnInfo (name = "action")
    public String action;

    @ColumnInfo (name = "details")
    public String details;

    @ColumnInfo(name = "created_at", defaultValue = "(strftime('%s','now'))")
    public long created_at;

}
