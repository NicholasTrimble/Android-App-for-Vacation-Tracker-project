package com.nicholastrimble.vacationscheduler.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(foreignKeys = @ForeignKey(
        entity = Vacation.class,
        parentColumns = "id",
        childColumns = "vacationId",
        onDelete = ForeignKey.CASCADE
))
public class Excursion {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public int vacationId;

    public String title;

    public String date;
}
