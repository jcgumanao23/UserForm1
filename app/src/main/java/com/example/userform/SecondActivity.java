package com.example.userform;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class SecondActivity extends AppCompatActivity {

    TextView tvName, tvAge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvName = findViewById(R.id.tvName);
        tvAge = findViewById(R.id.tvAge);

        String name = getIntent().getStringExtra("name");
        String gender = getIntent().getStringExtra("gender");
        long birthMillis = getIntent().getLongExtra("birthMillis", 0);

        String prefix = gender.equals("Female") ? "Ms. " : "Mr. ";
        tvName.setText(prefix + name);

        Calendar dob = Calendar.getInstance();
        dob.setTimeInMillis(birthMillis);

        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
        if (today.get(Calendar.DAY_OF_YEAR) < dob.get(Calendar.DAY_OF_YEAR)) {
            age--;
        }

        tvAge.setText("Age: " + age);
    }
}