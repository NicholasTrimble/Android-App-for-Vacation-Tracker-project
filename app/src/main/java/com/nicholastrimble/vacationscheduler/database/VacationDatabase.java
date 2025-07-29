package com.nicholastrimble.vacationscheduler.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.nicholastrimble.vacationscheduler.dao.ExcursionDao;
import com.nicholastrimble.vacationscheduler.dao.VacationDao;
import com.nicholastrimble.vacationscheduler.entities.Vacation;

@Database(entities = {Vacation.class}, version = 1)
public abstract class VacationDatabase extends RoomDatabase {
    private static VacationDatabase INSTANCE;

    public abstract VacationDao vacationDao();

    public static synchronized VacationDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    VacationDatabase.class,
                    "vacation_db"
            ).fallbackToDestructiveMigration().build();
        }
        return INSTANCE;
    }
    public abstract ExcursionDao excursionDao();
}
