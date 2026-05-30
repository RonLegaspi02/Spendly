package com.spendly.app.util;

import java.util.Calendar;

public class WeekUtil {

    public static String getCurrentWeekKey() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int week = cal.get(Calendar.WEEK_OF_YEAR);
        return year + "-W" + String.format("%02d", week);
    }
}
