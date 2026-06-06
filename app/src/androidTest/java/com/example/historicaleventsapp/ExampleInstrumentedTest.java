package com.example.historicaleventsapp;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import static org.hamcrest.Matchers.anything;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void userCanSelectMonthAndSearchEvents() {
        onView(withId(R.id.monthSpinner)).perform(click());
        onData(anything()).atPosition(4).perform(click());

        onView(withId(R.id.daySpinner)).perform(click());
        onData(anything()).atPosition(24).perform(click());

        onView(withId(R.id.searchButton)).perform(click());
    }
}