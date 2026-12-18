package org.example.utils.mydates;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class MyDateCalendar {
    public static void main(String[] args) {
        var date=new Date();
        DateFormat formatter=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        System.out.println(date);
        System.out.println(formatter.format(date));
        var calendar=Calendar.getInstance();
        Date dateCalendar=calendar.getTime();
        System.out.println(dateCalendar);
        System.out.println(calendar.get(Calendar.YEAR));
        System.out.println(calendar.get(Calendar.MONTH));
        System.out.println(calendar.get(Calendar.DAY_OF_MONTH));
        System.out.println(calendar.get(Calendar.HOUR_OF_DAY));
        System.out.println(calendar.get(Calendar.DAY_OF_YEAR));
        System.out.println(calendar.get(Calendar.DAY_OF_WEEK));
    }
}
