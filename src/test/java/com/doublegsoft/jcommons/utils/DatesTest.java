/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.doublegsoft.jcommons.utils;

import java.util.Calendar;
import java.util.Date;

import javax.xml.datatype.XMLGregorianCalendar;
import org.junit.Test;

import junit.framework.Assert;

/**
 *
 * @author christian
 */
public class DatesTest {
    
    @Test
    public void shouldBe2() {
        Calendar cal = Calendar.getInstance();
        cal.set(2013, 1, 2);
        Date d0 = cal.getTime();
        cal.set(2013, 1, 4);
        Date d1 = cal.getTime();
        Assert.assertEquals(-2, Dates.diff(d0, d1));
    }
    
    @Test
    public void shouldBe31() {
        Calendar cal = Calendar.getInstance();
        cal.set(2013, 0, 5);
        System.out.println(cal.getTime());
        Date d0 = cal.getTime();
        cal.set(2013, 1, 5);
        Date d1 = cal.getTime();
        Assert.assertEquals(-31, Dates.diff(d0, d1));
    }
    
    @Test
    public void shouldBe_1_5_2013() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, 2012);
        cal.set(Calendar.MONDAY, Calendar.DECEMBER);
        cal.set(Calendar.DATE, 31);
        Date date = cal.getTime();
        date = Dates.add(date, 0, 0, 5, 0, 0, 0);
        cal.setTime(date);
        Assert.assertEquals(2013, cal.get(Calendar.YEAR));
        Assert.assertEquals(Calendar.JANUARY, cal.get(Calendar.MONTH));
        Assert.assertEquals(5, cal.get(Calendar.DATE));
    }
    
    @Test
    public void shouldBeAtTheSameWeek() {
        Assert.assertTrue(Dates.isAtTheSameWeek(Calendar.SATURDAY, new Date(), new Date()));
        
        Date date0 = Dates.make(2013, 2, 3);
        Date date1 = Dates.make(2013, 2, 4);
        Assert.assertTrue(Dates.isAtTheSameWeek(Calendar.SUNDAY, date0, date1));
        
        date0 = Dates.make(2013, 2, 2);
        date1 = Dates.make(2013, 2, 3);
        Assert.assertTrue(Dates.isAtTheSameWeek(Calendar.SATURDAY, date0, date1));
    }
    
    @Test
    public void shouldNotBeAtTheSameWeek() {
        Date date0 = Dates.make(2013, 2, 2);
        Date date1 = Dates.make(2013, 2, 9);
        Assert.assertFalse(Dates.isAtTheSameWeek(Calendar.SATURDAY, date0, date1));
    }
    
    @Test
    public void shouldBeFromOrToXMLDate() {
        Date date = Dates.make(2013, 2, 3, 18, 0, 0);
        System.out.println("Date is " + date);
        XMLGregorianCalendar xmlDate = Dates.toXMLDate(date);
        xmlDate.setTimezone(0);
        System.out.println("Timezone is " + xmlDate.getTimezone());
        Assert.assertEquals(2013, xmlDate.getYear());
        Assert.assertEquals(2, xmlDate.getMonth());
        Assert.assertEquals(3, xmlDate.getDay());
        
        xmlDate.setTimezone(60 * -12);
        System.out.println("xmlDate is " + xmlDate);
        date = Dates.fromXMLDate(xmlDate);
        System.out.println("Date is " + date);
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        Assert.assertEquals(2013, cal.get(Calendar.YEAR));
        Assert.assertEquals(2, cal.get(Calendar.MONTH) + 1);
        Assert.assertEquals(4, cal.get(Calendar.DATE));
    }
    
}
