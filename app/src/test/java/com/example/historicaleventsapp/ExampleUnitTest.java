package com.example.historicaleventsapp;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ExampleUnitTest {

    @Test
    public void februaryShouldHave28Days() {
        int month = 2;
        int maxDay;

        if (month == 2) {
            maxDay = 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDay = 30;
        } else {
            maxDay = 31;
        }

        assertEquals(28, maxDay);
    }

    @Test
    public void aprilShouldHave30Days() {
        int month = 4;
        int maxDay;

        if (month == 2) {
            maxDay = 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDay = 30;
        } else {
            maxDay = 31;
        }

        assertEquals(30, maxDay);
    }

    @Test
    public void januaryShouldHave31Days() {
        int month = 1;
        int maxDay;

        if (month == 2) {
            maxDay = 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDay = 30;
        } else {
            maxDay = 31;
        }

        assertEquals(31, maxDay);
    }
}