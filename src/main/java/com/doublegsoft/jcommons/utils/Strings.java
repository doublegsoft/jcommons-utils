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

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * String utility is to encapsulate most of string operations.
 *
 * @author Christian Gann
 *
 * @since 1.0
 *
 * @version 1.0.0 - Created StringUtil class on Jun 11, 2011
 *
 * 1.1.0 - Renamed column2Field to column2Java on Jun 21, 2011.
 *
 * 1.2.0 - Added compare() method.
 */
public final class Strings {

    /**
     * global empty string definition.
     */
    public static final String EMPTY_STRING = "";

    /**
     * Checks the given str is empty(including null) or not.
     *
     * @param str checking string
     *
     * @return true is empty and false is not
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static boolean isBlank(String str) {
        if (str == null || trim(str).isEmpty()) {
            return true;
        }
        return false;
    }

    /**
     * Trims the string. If the string is null, and gets an empty string.
     *
     * @param str
     *          the string to trim
     *
     * @return the trimmed string
     *
     * @since 2.0
     */
    public static String trim(String str) {
        if (str == null) {
            return "";
        }
        return str.trim();
    }


    /**
     * Make first alpabet of the given str lower case.
     *
     * @param str - string
     *
     * @return String - converted string
     */
    public static String decapitalize(String str) {
        if (str == null) {
            return EMPTY_STRING;
        }
        str = str.trim();
        if (str.length() == 0) {
            return str;
        }
        return str.substring(0, 1).toLowerCase() + str.substring(1);
    }

    /**
     * Make first alpabet of the given str upper case.
     *
     * @param str - string
     *
     * @return String - converted string
     */
    public static String capitalize(String str) {
        if (str == null) {
            return EMPTY_STRING;
        }
        str = str.trim();
        if (str.length() == 0) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
    
    /**
     * Checks the given string are all upper cases.
     * 
     * @param str
     *          the checking string
     * 
     * @return {@code true} or {@code false}
     */
    public static boolean areAllUpperCases(String str) {
        if (str == null) {
            return false;
        }
        for (char ch : str.toCharArray()) {
            if (!Character.isUpperCase(ch)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Make the given str encrypted by MD5 algorithm.
     *
     * @param str - string
     *
     * @return String - encrypted string
     */
    public static String md5(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest algorithm = MessageDigest.getInstance("MD5");
            algorithm.reset();
            algorithm.update(str.getBytes());
            byte messageDigest[] = algorithm.digest();
            StringBuilder hexString = new StringBuilder();
            for (int i = 0; i < messageDigest.length; i++) {
                String hex = Integer.toHexString(0xFF & messageDigest[i]);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException nsae) {
        }
        return null;
    }
    
    /**
     * Encrypts the given origianl string using SHA algorithm.
     * 
     * @param original
     *          original string to encrypt
     * 
     * @return encrypted string 
     */
    public static String sha(String original) {
        if (original == null) {
            return null;
        }
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("SHA");
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
        try {
            md.update(original.getBytes("UTF-8")); 
        } catch (UnsupportedEncodingException e) {
            return null;
        }

        byte raw[] = md.digest();
        String hash = Base64.getEncoder().encodeToString(raw);
        return hash;
    }

    /**
     * Compares two strings with my algorithm and ignores String#compareTo
     * method.
     *
     * @param s1 String - the first string
     *
     * @param s2 String - the second string
     *
     * @return int - a negative integer, zero, or a positive integer as the
     * first argument is less than, equal to, or greater than the second.
     */
    public static int compare(String s1, String s2) {
        int l1 = s1.length();
        int l2 = s2.length();
        for (int i = 0; i < l1 && i < l2; i++) {
            int i1 = s1.charAt(i);
            int i2 = s2.charAt(i);
            if (i1 > i2) {
                return 1;
            } else if (i1 < i2) {
                return -1;
            }
        }
        if (l1 > l2) {
            return 1;
        } else if (l1 < l2) {
            return -1;
        }
        return 0;
    }

    /**
     * Removes prefix string of the given string.
     *
     * @param string - original string
     *
     * @param prefix - prefix string
     *
     * @return String - string removed prefix
     */
    public static String removePrefix(String string, String prefix) {
        string = string == null ? null : string.trim();
        prefix = prefix == null ? null : prefix.trim();
        if (string == null || string.length() == 0) {
            return string;
        }
        if (prefix == null || prefix.length() == 0) {
            return string;
        }
        if (string.indexOf(prefix) != 0) {
            return string;
        }
        return string.substring(prefix.length());
    }

    /**
     * be forbiden to construct it
     */
    private Strings() {
    }
}
