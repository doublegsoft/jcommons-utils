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

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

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
    
    /**
     * Hids the constructor.
     */
    private Dates() {
        
    }
    
}
