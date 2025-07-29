package com.nicholastrimble.vacationscheduler.ui;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.nicholastrimble.vacationscheduler.R;

public class AddEditExcursionActivity extends AppCompatActivity {
    public static final String EXTRA_TITLE = "com.example.vacationscheduler.EXTRA_TITLE";
    public static final String EXTRA_DATE = "com.example.vacationscheduler.EXTRA_DATE";
    public static final String EXTRA_ID = "com.example.vacationscheduler.EXTRA_ID";
    public static final String EXTRA_VACATION_ID = "com.example.vacationscheduler.EXTRA_VACATION_ID";

    private EditText editTitle, editDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_excursion);

        editTitle = findViewById(R.id.edit_excursion_title);
        editDate = findViewById(R.id.edit_excursion_date);

        Intent intent = getIntent();
        if (intent.hasExtra(EXTRA_ID)) {
            setTitle("Edit Excursion");
            editTitle.setText(intent.getStringExtra(EXTRA_TITLE));
            editDate.setText(intent.getStringExtra(EXTRA_DATE));
        } else {
            setTitle("Add Excursion");
        }
    }

    public void saveExcursion(View view) {
        String title = editTitle.getText().toString().trim();
        String date = editDate.getText().toString().trim();

        if (title.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate date format
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        sdf.setLenient(false);

        try {
            sdf.parse(date);
        } catch (ParseException e) {
            Toast.makeText(this, "Invalid date format", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent data = new Intent();
        data.putExtra(EXTRA_TITLE, title);
        data.putExtra(EXTRA_DATE, date);

        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        if (id != -1) data.putExtra(EXTRA_ID, id);

        int vacationId = getIntent().getIntExtra(EXTRA_VACATION_ID, -1);
        data.putExtra(EXTRA_VACATION_ID, vacationId);

        setResult(RESULT_OK, data);
        finish();
    }
}
