/*
 * jcommons-utils
 *
 * Copyright (C) 2011-? doublegsoft
 *
 * jcommons-utils is a open source software. Permission is hereby granted, free of
 * charge, to any person obtaining a copy of this software and associated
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

import java.sql.Date;
import java.sql.Time;
import java.text.SimpleDateFormat;

/**
 * SafeDateTime parses date or time safely.
 *
 * @author          Christian Gann
 *
 * @since           1.0
 *
 * @version         1.0.0
 */
public final class SafeDateTime {

    /**
     * Parses the given obj to {@link java.sql.Date} object.
     *
     * @param           obj - need to convert
     *
     * @return          {@link java.sql.Date} - the converted value
     */
    public static Date safeDate(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date)obj;
        }
        if (obj instanceof java.util.Date) {
            return new Date(((java.util.Date)obj).getTime());
        }
        try {
            return Date.valueOf(obj.toString());
        } catch (Exception ex) {
            return null;
        }
    }

    public static Date safeDate(Object obj, String format) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date)obj;
        }
        if (obj instanceof java.util.Date) {
            return new Date(((java.util.Date)obj).getTime());
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            return new Date(sdf.parse(obj.toString()).getTime());
        } catch (Exception ex) {
            return null;
        }
    }

     /**
     * Parses the given obj to {@link java.sql.Time} object.
     *
     * @param           obj - need to convert
     *
     * @return          {@link java.sql.Time} - the converted value
     */
    public static Time safeTime(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Time) {
            return (Time)obj;
        }
        if (obj instanceof java.util.Date) {
            return new Time(((java.util.Date)obj).getTime());
        }
        try {
            return Time.valueOf(obj.toString());
        } catch (Exception ex) {
            return null;
        }
    }

    private SafeDateTime() {}

}
