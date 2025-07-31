package com.nicholastrimble.vacationscheduler.entities;

import androidx.room.Entity;
<<<<<<< HEAD
import androidx.room.PrimaryKey;

@Entity(tableName = "excursions")
public class Excursion {

    @PrimaryKey(autoGenerate = true)
    private int excursionID;
    private String excursionTitle;
    private int vacationID;
    private String excursionDate;

    public Excursion(int excursionID, String excursionTitle, int vacationID, String excursionDate) {
        this.excursionID = excursionID;
        this.excursionTitle = excursionTitle;
        this.vacationID = vacationID;
        this.excursionDate = excursionDate;
    }

    public int getExcursionID() {
        return excursionID;
    }

    public void setExcursionID(int excursionID) {
        this.excursionID = excursionID;
    }

    public String getExcursionTitle() {
        return excursionTitle;
    }

    public void setExcursionTitle(String excursionTitle) {
        this.excursionTitle = excursionTitle;
    }

    public int getVacationID() {
        return vacationID;
    }

    public void setVacationID(int vacationID) {
        this.vacationID = vacationID;
    }

    public String getExcursionDate() {
        return excursionDate;
    }

    public void setExcursionDate(String excursionDate) {
        this.excursionDate = excursionDate;
    }
}
=======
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
>>>>>>> 66c4918b0bb086b344e6febdbc1a0d367e71602b
