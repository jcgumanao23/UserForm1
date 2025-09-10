package com.example.userform;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etName, etBirthdate;
    RadioButton rbMale, rbFemale;
    Button btnNext;
    Calendar birthDateCalendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etBirthdate = findViewById(R.id.etBirthdate);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        btnNext = findViewById(R.id.btnNext);

        birthDateCalendar = Calendar.getInstance();

        etBirthdate.setOnClickListener(v -> {
            int year = birthDateCalendar.get(Calendar.YEAR);
            int month = birthDateCalendar.get(Calendar.MONTH);
            int day = birthDateCalendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this,
                    (DatePicker view, int selectedYear, int selectedMonth, int selectedDay) -> {
                        etBirthdate.setText(selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear);
                        birthDateCalendar.set(selectedYear, selectedMonth, selectedDay);
                    }, year, month, day);
            datePickerDialog.show();
        });


        btnNext.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String gender = rbMale.isChecked() ? "Male" : "Female";
            long birthMillis = birthDateCalendar.getTimeInMillis();

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("gender", gender);
            intent.putExtra("birthMillis", birthMillis);
            startActivity(intent);
        });
    }
}