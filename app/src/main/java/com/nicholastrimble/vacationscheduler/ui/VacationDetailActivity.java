package com.nicholastrimble.vacationscheduler.ui;


import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.nicholastrimble.vacationscheduler.R;
import com.nicholastrimble.vacationscheduler.database.Repository;
import com.nicholastrimble.vacationscheduler.entities.Vacation;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class VacationDetailActivity extends AppCompatActivity {

    EditText titleInput, hotelInput, startInput, endInput;
    Button saveButton, deleteButton;
    com.nicholastrimble.vacationscheduler.ui.Repository repository;
    int vacationId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_detail);

        repository = new Repository(getApplication());

        titleInput = findViewById(R.id.titleEditText);
        hotelInput = findViewById(R.id.hotelEditText);
        startInput = findViewById(R.id.startDateEditText);
        endInput = findViewById(R.id.endDateEditText);
        saveButton = findViewById(R.id.saveButton);
        deleteButton = findViewById(R.id.deleteButton);

        if (getIntent().hasExtra("id")) {
            vacationId = getIntent().getIntExtra("id", -1);
            titleInput.setText(getIntent().getStringExtra("title"));
            hotelInput.setText(getIntent().getStringExtra("hotel"));
            startInput.setText(getIntent().getStringExtra("start"));
            endInput.setText(getIntent().getStringExtra("end"));
        }

        saveButton.setOnClickListener(v -> {
            String title = titleInput.getText().toString().trim();
            String hotel = hotelInput.getText().toString().trim();
            String start = startInput.getText().toString().trim();
            String end = endInput.getText().toString().trim();

            if (title.isEmpty() || hotel.isEmpty() || start.isEmpty() || end.isEmpty()) {
                Toast.makeText(this, "Please fill out all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            Date startDate, endDate;

            try {
                startDate = sdf.parse(start);
                endDate = sdf.parse(end);

                if (endDate.before(startDate)) {
                    Toast.makeText(this, "End date must be after start date", Toast.LENGTH_SHORT).show();
                    return;
                }
            } catch (ParseException e) {
                Toast.makeText(this, "Please enter dates in MM/dd/yyyy format", Toast.LENGTH_SHORT).show();
                return;
            }

            Vacation vacation = new Vacation(
                    vacationId == -1 ? 0 : vacationId,
                    title,
                    hotel,
                    start,
                    end
            );

            if (vacationId == -1) {
                repository.insert(vacation);
            } else {
                repository.update(vacation);
            }
            finish();
        });


        deleteButton.setOnClickListener(v -> {
            if (vacationId != -1) {
                Vacation vacation = new Vacation(vacationId, "", "", "", "");
                repository.delete(vacation);
            }
            finish();
        });
    }
    private void loadExcursions(int vacationId) {
        RecyclerView recyclerView = findViewById(R.id.recycler_view_excursions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        ExcursionAdapter adapter = new ExcursionAdapter();
        recyclerView.setAdapter(adapter);

        AppDatabase db = Room.databaseBuilder(getApplicationContext(),
                AppDatabase.class, "vacation-db").allowMainThreadQueries().build();

        List<Excursion> excursions = db.excursionDao().getExcursionsForVacation(vacationId);
        adapter.setExcursions(excursions);

        adapter.setOnItemClickListener(excursion -> {
            Intent intent = new Intent(VacationDetailActivity.this, AddEditExcursionActivity.class);
            intent.putExtra(AddEditExcursionActivity.EXTRA_ID, excursion.id);
            intent.putExtra(AddEditExcursionActivity.EXTRA_TITLE, excursion.title);
            intent.putExtra(AddEditExcursionActivity.EXTRA_DATE, excursion.date);
            intent.putExtra(AddEditExcursionActivity.EXTRA_VACATION_ID, excursion.vacationId);
            startActivityForResult(intent, EDIT_EXCURSION_REQUEST);
        });
    }
}