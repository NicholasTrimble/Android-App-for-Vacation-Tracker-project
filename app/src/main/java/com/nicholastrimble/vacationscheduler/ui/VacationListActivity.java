package com.nicholastrimble.vacationscheduler.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.nicholastrimble.vacationscheduler.R;
import com.nicholastrimble.vacationscheduler.database.Repository;
import com.nicholastrimble.vacationscheduler.entities.Vacation;

import java.util.List;

public class VacationListActivity extends AppCompatActivity {

    private Repository repository;
    private RecyclerView recyclerView;
    private VacationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_list);

        repository = new Repository(getApplication());
        recyclerView = findViewById(R.id.vacationRecyclerView);

        FloatingActionButton fab = findViewById(R.id.addVacationButton);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(this, VacationDetailActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Vacation> allVacations = repository.getAllVacations();
        adapter = new VacationAdapter(this, allVacations);
        recyclerView.setAdapter(adapter);
    }
}