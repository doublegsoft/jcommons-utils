/*
 * jcommons-utils
 *
 * Copyright (C) 2011-? doublegsoft
 *
 * jcommons-utils is a open source software. Permission is hereby granted, free
 * of charge, to any person obtaining a copy of this software and associated
 * documentation files (the "Software"), to deal in the Software without
 * restriction, including without limitation the rights to use, copy, modify,
 * merge, publish, distribute, sublicense, and/or sell copies of the Software,
 * and to permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:

 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.

 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package com.doublegsoft.jcommons.utils;

import java.sql.Timestamp;
import java.util.*;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

/**
 *
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 * 
 * @since 1.1
 * 
 * @version 1.0 - initial creation on 02/04/2013. <br/>
 */
public class Dates {
    
    private static final long ONE_DAY_TIME = 1000 * 60 * 60 * 24;

    public static final long MILLIS_OF_SECOND = 1000;

    public static final long MILLIS_OF_MINUTE = MILLIS_OF_SECOND * 60;

    public static final long MILLIS_OF_HOUR = MILLIS_OF_MINUTE * 60;

    public static final long MILLIS_OF_DAY = MILLIS_OF_HOUR * 24;

    /**
     * 
     * 
     * @param year
     * @param month
     * @param day
     * @param hour
     * @param minute
     * @param second
     * @return 
     */
    public static Date make(int year, int month, int day, int hour, int minute, int second) {
        Calendar cal = Calendar.getInstance();
        if (hour >= 12) {
            cal.set(Calendar.AM_PM, Calendar.PM);
        } else {
            cal.set(Calendar.AM_PM, Calendar.AM);
        }
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, month - 1);
        cal.set(Calendar.DATE, day);
        cal.set(Calendar.HOUR, hour >=12 ? hour - 12 : hour);
        cal.set(Calendar.MINUTE, minute);
        cal.set(Calendar.SECOND, second);
        return cal.getTime();
    }
    
    public static Date make(int year, int month, int day) {
        return make(year, month, day, 0, 0, 0);
    }
    
    /**
     * 
     * 
     * @param date0
     * @param date1
     * @return 
     */
    public static int diff(Date date0, Date date1) {
        return (int)((date0.getTime() - date1.getTime()) / ONE_DAY_TIME);
    }
    
    /**
     * Adds years, months, days, hours, minutes, seconds to the given date.
     * 
     * @param date
     *          the date to be added
     * 
     * @param years
     *          year count
     * 
     * @param months
     *          month count
     * 
     * @param days
     *          day count
     * 
     * @param hours
     *          hour count
     * 
     * @param minutes
     *          minute count
     * 
     * @param seconds
     *          second count
     * 
     * @return the changed {@link Date} object 
     */
    public static Date add(Date date, int years, int months, int days, int hours, int minutes, int seconds) {
        if (date == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.YEAR, years);
        cal.add(Calendar.MONTH, months);
        cal.add(Calendar.DATE, days);
        cal.add(Calendar.HOUR, hours);
        cal.add(Calendar.MINUTE, minutes);
        cal.add(Calendar.SECOND, seconds);
        return cal.getTime();
    }
    
    /**
     * Compares two {@link Date} objects is whether at the same week with the
     * default first week being {@link Calendar.SUNDAY}.
     * 
     * @param date0
     *          the date to be compared with the given date1
     * 
     * @param date1
     *          the date to be compared with the given date1
     * 
     * @return true is at the same week and false is not
     * 
     * @see #isAtTheSameWeek(int, java.util.Date, java.util.Date) 
     */
    public static boolean isAtTheSameWeek(Date date0, Date date1) {
        return isAtTheSameWeek(Calendar.SUNDAY, date0, date1);
    }
    
    /**
     * Compares two {@link Date} objects is whether at the same week with the
     * specified first day of week.
     * 
     * @param firstDayOfWeek
     *          the first day of week, and the valid values are  
     *          {@link Calendar.SUNDAY}, {@link Calendar.MONDAY},
     *          {@link Calendar.TUESDAY}, {@link Calendar.WEDNESDAY},
     *          {@link Calendar.THURSDAY}, {@link Calendar.FRIDAY},
     *          {@link Calendar.SATURDAY}
     * 
     * @param date0
     *          the date to be compared with the given date1
     * 
     * @param date1
     *          the date to be compared with the given date1
     * 
     * @return true is at the same week and false is not
     */
    public static boolean isAtTheSameWeek(int firstDayOfWeek, Date date0, Date date1) {
        if (date0 == null || date1 == null) {
            return false;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(date0);
        int year0 = cal.get(Calendar.YEAR);
        int month0 = cal.get(Calendar.MONTH);
        int day0 = cal.get(Calendar.DATE);
        cal.setTime(date1);
        int year1 = cal.get(Calendar.YEAR);
        int month1 = cal.get(Calendar.MONTH);
        int day1 = cal.get(Calendar.DATE);
        if (year0 == year1 && month0 == month1 && day0 == day1) {
            return true;
        }
        if (cal.get(Calendar.DAY_OF_WEEK) == firstDayOfWeek) {
            return false;
        }
        return Math.abs(diff(date0, date1)) < 7;
    }
    
    public static java.sql.Date toSQLDate(Date date) {
        if (date == null) {
            return null;
        }
        return new java.sql.Date(date.getTime());
    }
    
    public static Date fromXMLDate(XMLGregorianCalendar xmlDate) {
        if (xmlDate == null) {
            return null;
        }
        return xmlDate.toGregorianCalendar().getTime();
    }
    
    /**
     * 
     * @param date
     * @return 
     */
    public static XMLGregorianCalendar toXMLDate(Date date) {
        if (date == null) {
            return null;
        }
        GregorianCalendar retVal = new GregorianCalendar();
        retVal.setTime(date);
        try  {
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(retVal);
        } catch (DatatypeConfigurationException ex) {
            return null;
        }
    }

    public static Date valueOf(String str) {
        Date retVal = null;
        try {
            retVal = Timestamp.valueOf(str);
        } catch (Exception ex) {

        }
        if (retVal != null) {
            return retVal;
        }
        try {
            retVal = java.sql.Date.valueOf(str);
        } catch (Exception ex) {

        }
        return retVal;
    }

    /**
     * Gets the {@link Date} instance with the year, month, day and hour.
     *
     * @param year
     *            the year
     *
     * @param month
     *            the month, one-based
     *
     * @param day
     *            the day of month
     *
     * @param hour
     *            the hour of day
     *
     * @return the date
     */
    public static Date valueOf(int year, int month, int day, int hour) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, month);
        cal.set(Calendar.DAY_OF_MONTH, day);
        cal.set(Calendar.HOUR_OF_DAY, hour);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /**
     * Gets this month {@link Date} object with the given date.
     *
     * @param date
     *            any date
     *
     * @return the month {@link Date} object
     */
    public static Date month(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    public static List<Date> monthdays(Date date) {
        List<Date> retVal = new ArrayList<>();
        Date first = month(date);
        Calendar cal = Calendar.getInstance();
        cal.setTime(first);
        int last = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        for (int i = 0; i < last; i++) {
            retVal.add(increment(first, Calendar.DATE, i));
        }
        return retVal;
    }

    public static List<Date> weekdays(Date date) {
        List<Date> retVal = new ArrayList<>();
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        for (int i = 0; i < 7; i++) {
            retVal.add(increment(cal.getTime(), Calendar.DATE, i));
        }
        return retVal;
    }

    /**
     * Gets the {@link Date} object before the given date.
     *
     * @param date
     *            any date
     *
     * @param offset
     *            the time offset
     *
     * @param field
     *            the time field
     *
     * @return the {@link Date} object before the given date
     */
    public static Date before(Date date, int offset, int field) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(field, -offset);
        return cal.getTime();
    }

    public static String today() {
        return stringify(new Date(System.currentTimeMillis()));
    }

    public static String yesterday() {
        return stringify(increment(new Date(System.currentTimeMillis()), Calendar.DAY_OF_MONTH, -1));
    }

    /**
     * It is the default function to convert data to string.
     *
     * @param date
     *            the date
     *
     * @return the date string
     */
    public static String stringify(Date date) {
        return stringify(date, Calendar.DATE);
    }

    /**
     * Stringifies the given date.
     * <p>
     * Example:
     *
     * <pre>
     * {@code
     * Dates.stringify(Timestamp.valueOf("2017-01-01 12:05:00")); // 2017-01-01
     * Dates.stringify(Timestamp.valueOf("2017-01-01 12:05:00"), Calendar.YEAR); // 2017
     * Dates.stringify(Timestamp.valueOf("2017-01-01 12:05:00"), Calendar.MONTH); // 2017-01
     * Dates.stringify(Timestamp.valueOf("2017-01-01 12:05:00"), Calendar.DATE); // 2017-01-01
     * Dates.stringify(Timestamp.valueOf("2017-01-01 12:05:00"), Calendar.HOUR); // 2017-01-01 12:00
     * Dates.stringify(Timestamp.valueOf("2017-01-01 12:05:00"), Calendar.MINUTE); // 2017-01-01 12:05
     * }
     * </pre>
     *
     * @param date
     *            the date
     *
     * @param field
     *            the calendar field
     *
     * @return the date string
     *
     * @see Calendar
     */
    public static String stringify(Date date, int field) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        switch (field) {
            case Calendar.YEAR:
                return String.format("%d", cal.get(Calendar.YEAR));
            case Calendar.MONTH:
                return String.format("%d-%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1);
            case Calendar.DATE:
                return String.format("%d-%02d-%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH));
            case Calendar.HOUR_OF_DAY:
                return String.format("%d-%02d-%02d %02d:00", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY));
            case Calendar.MINUTE:
                return String.format("%d-%02d-%02d %02d:%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE));
            case Calendar.SECOND:
                return String.format("%d-%02d-%02d %02d:%02d:%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    cal.get(Calendar.SECOND));
            case Calendar.MILLISECOND:
                return String.format("%d-%02d-%02d %02d:%02d:%02d.%03d", cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    cal.get(Calendar.SECOND),
                    cal.get(Calendar.MILLISECOND));
            default:
                return String.format("%d-%02d-%02d %02d:00", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY));
        }
    }

    public static String compact(Date date, int field) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        switch (field) {
            case Calendar.YEAR:
                return String.format("%d", cal.get(Calendar.YEAR));
            case Calendar.MONTH:
                return String.format("%d%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1);
            case Calendar.DATE:
                return String.format("%d%02d%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH));
            case Calendar.HOUR_OF_DAY:
                return String.format("%d%02d%02d%02d00", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY));
            case Calendar.MINUTE:
                return String.format("%d%02d%02d%02d%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE));
            case Calendar.SECOND:
                return String.format("%d%02d%02d%02d%02d%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    cal.get(Calendar.SECOND));
            case Calendar.MILLISECOND:
                return String.format("%d%02d%02d%02d%02d%02d%03d", cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    cal.get(Calendar.SECOND),
                    cal.get(Calendar.MILLISECOND));
            default:
                return String.format("%d%02d%02d%02d00", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY));
        }
    }

    /**
     * Increments the value by the given date.
     * <p>
     * Example:
     *
     * <pre>
     * {@code
     * Dates.zero(Timestamp.valueOf("2017-01-01 12:05:00"), Calendar.HOUR, Calendar.MINUTE); // 2017-01-01 00:00:00
     * }
     * </pre>
     *
     * @param date
     *            the date
     *
     * @param field
     *            the calendar field
     *
     * @param value
     *            the operating value, could be negative
     *
     * @return the date after being operated
     */
    public static Date increment(Date date, int field, int value) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(field, value);
        return cal.getTime();
    }

    /**
     * Fills zero value to the fields of the given date.
     *
     * @param date
     *            the date
     *
     * @param fields
     *            the calendar fields
     *
     * @return the zeroed date
     */
    public static Date zero(Date date, int... fields) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        for (int f : fields) {
            cal.set(f, 0);
        }
        return cal.getTime();
    }

    /**
     * Gets the calendar field value of the given date.
     *
     * @param date
     *            the date
     *
     * @param field
     *            the calendar field
     *
     * @return the time field value
     */
    public static int get(Date date, int field) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(field);
    }

    /**
     * Calculates the difference value with two dates and calendar field.
     *
     * @param base
     *            the base date
     *
     * @param sub
     *            the other date
     *
     * @param field
     *            the calendar field
     *
     * @return the difference value
     */
    public static double diff(Date base, Date sub, int field) {
        double diff = base.getTime() - sub.getTime();
        switch (field) {
            case Calendar.HOUR:
            case Calendar.HOUR_OF_DAY:
                return diff / MILLIS_OF_HOUR;
            case Calendar.SECOND:
                return diff / MILLIS_OF_SECOND;
            case Calendar.MINUTE:
                return diff / MILLIS_OF_MINUTE;
            case Calendar.DAY_OF_MONTH:
                return diff / MILLIS_OF_DAY;
            case Calendar.MILLISECOND:
            default:
                return diff;
        }
    }

    public static int[] age(Date date) {
        int years = 0;
        int months = 0;
        int days = 0;

        //create calendar object for birth day
        Calendar birthDay = Calendar.getInstance();
        birthDay.setTimeInMillis(date.getTime());

        //create calendar object for current day
        long currentTime = System.currentTimeMillis();
        Calendar now = Calendar.getInstance();
        now.setTimeInMillis(currentTime);

        //Get difference between years
        years = now.get(Calendar.YEAR) - birthDay.get(Calendar.YEAR);
        int currMonth = now.get(Calendar.MONTH) + 1;
        int birthMonth = birthDay.get(Calendar.MONTH) + 1;

        //Get difference between months
        months = currMonth - birthMonth;

        //if month difference is in negative then reduce years by one
        //and calculate the number of months.
        if (months < 0)
        {
            years--;
            months = 12 - birthMonth + currMonth;
            if (now.get(Calendar.DATE) < birthDay.get(Calendar.DATE))
                months--;
        } else if (months == 0 && now.get(Calendar.DATE) < birthDay.get(Calendar.DATE))
        {
            years--;
            months = 11;
        }

        //Calculate the days
        if (now.get(Calendar.DATE) > birthDay.get(Calendar.DATE))
            days = now.get(Calendar.DATE) - birthDay.get(Calendar.DATE);
        else if (now.get(Calendar.DATE) < birthDay.get(Calendar.DATE))
        {
            int today = now.get(Calendar.DAY_OF_MONTH);
            now.add(Calendar.MONTH, -1);
            days = now.getActualMaximum(Calendar.DAY_OF_MONTH) - birthDay.get(Calendar.DAY_OF_MONTH) + today;
        }
        else
        {
            days = 0;
            if (months == 12)
            {
                years++;
                months = 0;
            }
        }
        //Create new Age object
        return new int[]{days, months, years};
    }
    
    /**
     * Hids the constructor.
     */
    private Dates() {
        
    }
    
}
