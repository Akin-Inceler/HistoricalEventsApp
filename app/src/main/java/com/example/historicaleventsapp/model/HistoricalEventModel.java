package com.example.historicaleventsapp.model;

public class HistoricalEventModel {

    private String year;
    private String description;

    public HistoricalEventModel(String year, String description) {
        this.year = year;
        this.description = description;
    }

    public String getYear() {
        return year;
    }

    public String getDescription() {
        return description;
    }
}