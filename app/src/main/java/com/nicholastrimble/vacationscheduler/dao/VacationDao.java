package com.nicholastrimble.vacationscheduler.dao;

import androidx.room.*;
import com.nicholastrimble.vacationscheduler.entities.Vacation;

import java.util.List;

@Dao
public interface VacationDao {

    @Query("SELECT * FROM vacations")
    List<Vacation> getAllVacations();

    @Insert
    void insert(Vacation vacation);

    @Update
    void update(Vacation vacation);

    @Delete
    void delete(Vacation vacation);

    @Query("SELECT * FROM vacations WHERE id = :id")
    Vacation getVacationById(int id);
}
