package com.example.historicaleventsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText monthEditText;
    private EditText dayEditText;
    private Button searchButton;
    private Button randomButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        monthEditText = findViewById(R.id.monthEditText);
        dayEditText = findViewById(R.id.dayEditText);
        searchButton = findViewById(R.id.searchButton);
        randomButton = findViewById(R.id.randomButton);

        searchButton.setOnClickListener(v -> {
            String monthText = monthEditText.getText().toString().trim();
            String dayText = dayEditText.getText().toString().trim();

            if (monthText.isEmpty() || dayText.isEmpty()) {
                Toast.makeText(this, "Please enter month and day", Toast.LENGTH_SHORT).show();
                return;
            }

            int month = Integer.parseInt(monthText);
            int day = Integer.parseInt(dayText);

            if (month < 1 || month > 12) {
                Toast.makeText(this, "Month must be between 1 and 12", Toast.LENGTH_SHORT).show();
                return;
            }

            if (day < 1 || day > 31) {
                Toast.makeText(this, "Day must be between 1 and 31", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, HistoricalEventDetailActivity.class);
            intent.putExtra("month", month);
            intent.putExtra("day", day);
            startActivity(intent);
        });

        randomButton.setOnClickListener(v -> {
            Random random = new Random();

            int month = random.nextInt(12) + 1;
            int day;

            if (month == 2) {
                day = random.nextInt(28) + 1;
            } else if (
                    month == 4 ||
                            month == 6 ||
                            month == 9 ||
                            month == 11
            ) {
                day = random.nextInt(30) + 1;
            } else {
                day = random.nextInt(31) + 1;
            }

            monthEditText.setText(String.valueOf(month));
            dayEditText.setText(String.valueOf(day));
        });
    }
}