package com.example.historicaleventsapp.controller;

import com.example.historicaleventsapp.model.HistoricalEventModel;
import com.example.historicaleventsapp.network.HistoricalEventApiClient;

import java.util.ArrayList;

public class HistoricalEventController {

    private HistoricalEventApiClient apiClient;

    public HistoricalEventController() {
        apiClient = new HistoricalEventApiClient();
    }

    public ArrayList<HistoricalEventModel> fetchHistoricalEvents(
            int month,
            int day
    ) throws Exception {

        return apiClient.getHistoricalEvents(month, day);
    }
}