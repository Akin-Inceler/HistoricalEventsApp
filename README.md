# Historical Events Android App

A modern Android application developed in Java using Android Studio.

The application allows users to discover important historical events from any selected date. Users can enter a month and day manually, generate a random date, view historical events in a card-based list, and share the results using Android's native share feature.

---

## Features

- Search historical events by month and day
- Fetch real-time data from a public historical events API
- Display historical events in a RecyclerView
- Card-based event design using CardView
- Random Date generator
- Share Events feature using Android Intent
- Multi-screen navigation
- Input validation
- Internet connection checking
- API error handling
- Scrollable event list
- Modern and clean UI design
- MVC architecture

---

## Technologies Used

- Java
- Android Studio
- REST API
- JSON Parsing
- AsyncTask
- ConstraintLayout
- RecyclerView
- CardView
- Android Intent
- MVC Architecture

---

## Project Structure

```text
com.example.historicaleventsapp
│
├── adapter
│   └── HistoricalEventAdapter.java
│
├── controller
│   └── HistoricalEventController.java
│
├── model
│   └── HistoricalEventModel.java
│
├── network
│   └── HistoricalEventApiClient.java
│
├── utils
│   └── NetworkUtils.java
│
├── MainActivity.java
└── HistoricalEventDetailActivity.java
```

---

## Screens

### Main Screen

The main screen allows users to enter a month and day. It also includes a Random Date button that automatically generates a valid date.

### Detail Screen

The detail screen displays historical events for the selected date using a RecyclerView and CardView layout. Users can go back or share the displayed events.

---

## API

This project uses the On This Day API:

```text
https://byabbe.se/on-this-day/
```

Example endpoint:

```text
https://byabbe.se/on-this-day/5/25/events.json
```

---

## Setup

1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/Historical-Events-Android-App.git
```

2. Open the project in Android Studio

3. Sync Gradle files

4. Run the application on an emulator or Android device

---

## How to Use

1. Enter a month number between 1 and 12
2. Enter a day number between 1 and 31
3. Tap Search Events
4. View historical events for the selected date
5. Use Random Date to generate a random valid date
6. Use Share Events to share the displayed historical events

---

## Architecture

The project follows the MVC architecture:

- Model: Stores historical event data
- View: Activities and XML layouts
- Controller: Handles app logic and communication between the View and API layer
- Network: Handles API requests and JSON parsing
- Adapter: Displays event data inside RecyclerView cards

---

## Error Handling

The application handles:

- Empty input fields
- Invalid month values
- Invalid day values
- No internet connection
- API connection errors
- Empty API results

---
