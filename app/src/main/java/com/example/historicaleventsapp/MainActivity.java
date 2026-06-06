package com.example.historicaleventsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Spinner monthSpinner;
    private Spinner daySpinner;
    private Button searchButton;

    private final String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        monthSpinner = findViewById(R.id.monthSpinner);
        daySpinner = findViewById(R.id.daySpinner);
        searchButton = findViewById(R.id.searchButton);

        setupMonthSpinner();
        setupDaySpinner(31);

        searchButton.setOnClickListener(v -> {
            int selectedMonth = monthSpinner.getSelectedItemPosition() + 1;
            int selectedDay = daySpinner.getSelectedItemPosition() + 1;

            Intent intent = new Intent(
                    MainActivity.this,
                    HistoricalEventDetailActivity.class
            );

            intent.putExtra("month", selectedMonth);
            intent.putExtra("day", selectedDay);

            startActivity(intent);
        });
    }

    private void setupMonthSpinner() {
        ArrayAdapter<String> monthAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                months
        );

        monthAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        monthSpinner.setAdapter(monthAdapter);

        monthSpinner.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id
                    ) {
                        int month = position + 1;
                        int maxDay = getMaxDayForMonth(month);
                        setupDaySpinner(maxDay);
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent
                    ) {
                    }
                }
        );
    }

    private void setupDaySpinner(int maxDay) {
        ArrayList<String> days = new ArrayList<>();

        for (int i = 1; i <= maxDay; i++) {
            days.add(String.valueOf(i));
        }

        ArrayAdapter<String> dayAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                days
        );

        dayAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        daySpinner.setAdapter(dayAdapter);
    }

    private int getMaxDayForMonth(int month) {
        if (month == 2) {
            return 28;
        }

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }

        return 31;
    }
}