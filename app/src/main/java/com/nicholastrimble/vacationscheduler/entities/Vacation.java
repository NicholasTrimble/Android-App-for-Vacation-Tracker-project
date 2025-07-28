package com.nicholastrimble.vacationscheduler.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "vacations")
public class Vacation {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;
    public String hotel;
    public String startDate;
    public String endDate;
}