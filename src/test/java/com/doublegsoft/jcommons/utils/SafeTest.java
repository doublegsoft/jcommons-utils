/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.doublegsoft.jcommons.utils;

import java.sql.Date;
import junit.framework.Assert;
import org.junit.Test;

/**
 *
 * @author christian
 */
public class SafeTest {

    @Test
    public void testDate() {
        Assert.assertEquals(Date.valueOf("2010-7-18"), SafeDateTime.safeDate("07/18/2010", "MM/dd/yyyy"));
    }

}
