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

import java.math.BigDecimal;

/**
 * SafeNumber converts object to specific object safely.
 *
 * @author          Christian Gann
 *
 * @since           1.0
 *
 * @version         1.0.0
 */
public class SafeNumber {

    /**
     * Converts the given obj to {@link java.lang.Integer} object.
     *
     * @param obj
     *          need to convert
     *
     * @return converted value
     */
    public static Integer safeInteger(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer)obj;
        }
        try {
            return Integer.valueOf(obj.toString());
        } catch (Exception ex) {
            return null;
        }
    }
    
    /**
     * Converts the given obj to int value.
     * 
     * @param obj
     *          need to convert
     * 
     * @param dflt
     *          default value if the given obj is not converted
     * 
     * @return converted value 
     */
    public static int safeInteger(Object obj, int dflt) {
        Integer retVal = safeInteger(obj);
        return retVal == null ? dflt : retVal;
    }

    /**
     * Converts the given obj to {@link java.lang.Long} object.
     *
     * @param obj
     *          need to convert
     *
     * @return converted value
     */
    public static Long safeLong(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return (Long)obj;
        }
        try {
            return Long.valueOf(obj.toString());
        } catch (Exception ex) {
            return null;
        }
    }
    
    /**
     * Converts the given obj to long value.
     * 
     * @param obj
     *          need to convert
     * 
     * @param dflt
     *          default value if the given obj is not converted
     * 
     * @return converted value 
     */
    public static long safeLong(Object obj, long dflt) {
        Integer retVal = safeInteger(obj);
        return retVal == null ? dflt : retVal;
    }

    /**
     * Converts the given obj to {@link java.math.BigDecimal} object.
     *
     * @param obj 
     *          need to convert
     *
     * @return converted value
     */
    public static BigDecimal safeBigDecimal(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return (BigDecimal)obj;
        }
        try {
            return new BigDecimal(obj.toString());
        } catch (Exception ex) {
            return null;
        }
    }

    private SafeNumber() {}

}
