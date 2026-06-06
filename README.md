# Historical Events Android App

A modern Android application developed in Java using Android Studio.

This application allows users to explore important historical events from a selected month and day. Events are retrieved from a public historical events API and displayed in an elegant card-based interface. Users can tap on any event card to open related information on Wikipedia.

---

## Features

* Select month using a Spinner
* Select day using a Spinner
* Automatic day limit adjustment based on the selected month
* Historical events retrieval from a public API
* RecyclerView-based event listing
* CardView design for events
* Open related Wikipedia search by tapping an event card
* Internet connection checking
* Error handling
* Multi-screen navigation
* Unit Testing
* Instrumented UI Testing
* Custom application icon
* Custom color palette inspired by vintage historical archives
* MVC Architecture

---

## Technologies Used

* Java
* Android Studio
* REST API
* JSON Parsing
* AsyncTask
* RecyclerView
* CardView
* ConstraintLayout
* Android Intents
* JUnit
* Espresso
* MVC Architecture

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
├── HistoricalEventDetailActivity.java
│
├── androidTest
│   └── ExampleInstrumentedTest.java
│
└── test
    └── ExampleUnitTest.java
```

---

## Screens

### Main Screen

Users can:

* Select a month
* Select a day
* Search historical events

### Historical Events Screen

Users can:

* Browse historical events
* Scroll through event cards
* Open Wikipedia information by tapping an event card
* Return to the main screen

---

## Screenshots
<img width="288" height="599" alt="Screenshot 2026-06-06 at 20 50 43" src="https://github.com/user-attachments/assets/9bcc22c5-8f4d-4957-852a-caeaade60648" />
<img width="288" height="599" alt="Screenshot 2026-06-06 at 20 51 08" src="https://github.com/user-attachments/assets/e9ade842-9736-4b81-a1b7-041fb9dac8bb" />

---

## API

This project uses the On This Day API:

https://byabbe.se/on-this-day/

Example:

```text
https://byabbe.se/on-this-day/10/25/events.json
```

---

## Testing

### Unit Tests

The project includes JUnit tests that verify:

* February contains 28 days
* April contains 30 days
* January contains 31 days

### Instrumented Tests

The project includes Espresso UI tests that verify:

* Month selection
* Day selection
* Search button functionality

---

## Setup

1. Clone the repository

```bash
git clone https://github.com/Akin-Inceler/HistoricalEventsApp.git
```

2. Open the project in Android Studio

3. Sync Gradle files

4. Build the project

```bash
Build → Assemble Project
```

5. Run the application on an Android device or emulator

---

## How To Use

1. Select a month from the dropdown list
2. Select a day from the dropdown list
3. Press **Search Events**
4. Browse historical events for the selected date
5. Tap any event card to open related information on Wikipedia

---

## Architecture

This project follows the MVC (Model-View-Controller) architecture.

### Model

Stores event data.

### View

Activities, RecyclerView and XML layouts.

### Controller

Handles communication between the UI and the API layer.

### Network

Handles API requests and JSON processing.

### Adapter

Displays event data inside RecyclerView cards.

---

## Author

Developed by Akin Inceler
