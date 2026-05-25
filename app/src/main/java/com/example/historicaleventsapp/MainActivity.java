package com.example.historicaleventsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText monthEditText;
    private EditText dayEditText;
    private Button searchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        monthEditText = findViewById(R.id.monthEditText);
        dayEditText = findViewById(R.id.dayEditText);
        searchButton = findViewById(R.id.searchButton);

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
    }
}