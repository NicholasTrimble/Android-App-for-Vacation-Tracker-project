package com.nicholastrimble.vacationscheduler.ui;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.nicholastrimble.vacationscheduler.R;

import java.text.SimpleDateFormat;
import java.util.Date;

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
        String vacationStartStr = getIntent().getStringExtra("VACATION_START");
        String vacationEndStr = getIntent().getStringExtra("VACATION_END");

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            Date excursionDate = sdf.parse(date);
            Date vacationStart = sdf.parse(vacationStartStr);
            Date vacationEnd = sdf.parse(vacationEndStr);

            if (excursionDate.before(vacationStart) || excursionDate.after(vacationEnd)) {
                Toast.makeText(this, "Excursion must be within vacation dates", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (ParseException e) {
            Toast.makeText(this, "Invalid date format", Toast.LENGTH_SHORT).show();
            return;
        }
}
