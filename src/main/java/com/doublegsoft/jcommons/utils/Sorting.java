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

import java.util.Comparator;

/**
 * Encapsulates sorting functions.
 *
 * @author          Christian Gann
 *
 * @since           1.0
 *
 * @version         1.0.0 - created Sorting class on Jun 12, 2011.
 */
public final class Sorting {

    /**
     * Sorts the given objs by ascending order.
     *
     * @param           <T> - generic type
     *
     * @param           objs - sorted array
     *
     * @param           comparator - Comparator object
     */
    public static <T> void asc(T[] objs, Comparator<T> comparator) {
        if (objs == null || objs.length == 1) {
            return;
        }
        int len = objs.length;
        for (int i = 0; i < len; i++) {
            for (int j = 1; j < len - i; j++) {
                if (comparator.compare(objs[j - 1], objs[j]) == 1) {
                    T temp = objs[j];
                    objs[j] = objs[j - 1];
                    objs[j - 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts the given objs by ascending order.
     *
     * @param           objs - sorted Comparable object array
     */
    public static void asc(Comparable[] objs) {
        if (objs == null || objs.length == 1) {
            return;
        }
        int len = objs.length;
        for (int i = 0; i < len; i++) {
            for (int j = 1; j < len - i; j++) {
                if (objs[j - 1].compareTo(objs[j]) == 1) {
                    Comparable temp = objs[j];
                    objs[j] = objs[j - 1];
                    objs[j - 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts integer array by ascending order.
     *
     * @param           values - integer array
     */
    public static void asc(int[] values) {
        if (values == null || values.length == 0) {
            return;
        }
        int len = values.length;
        for (int i = 0; i < len; i++) {
            for (int j = 1; j < len - i; j++) {
                if (values[j - 1] > values[j]) {
                    int temp = values[j];
                    values[j] = values[j - 1];
                    values[j - 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts long array by ascending order.
     *
     * @param           values - long array
     */
    public static void asc(long[] values) {
        if (values == null || values.length == 0) {
            return;
        }
        int len = values.length;
        for (int i = 0; i < len; i++) {
            for (int j = 1; j < len - i; j++) {
                if (values[j - 1] > values[j]) {
                    long temp = values[j];
                    values[j] = values[j - 1];
                    values[j - 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts the given objs by descending order.
     *
     * @param           <T> - generic type
     *
     * @param           objs - sorted array
     *
     * @param           comparator - Comparator object
     */
    public static <T> void desc(T[] objs, Comparator<T> comparator) {
        if (objs == null || objs.length == 1) {
            return;
        }
        int len = objs.length;
        for (int i = 0; i < len; i++) {
            for (int j = 1; j < len - i; j++) {
                if (comparator.compare(objs[j - 1], objs[j]) == -1) {
                    T temp = objs[j];
                    objs[j] = objs[j - 1];
                    objs[j - 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts the given objs by descending order.
     *
     * @param           objs - sorted Comparable object array
     */
    public static void desc(Comparable[] objs) {
        if (objs == null || objs.length == 1) {
            return;
        }
        int len = objs.length;
        for (int i = 0; i < len; i++) {
            for (int j = 1; j < len - i; j++) {
                if (objs[j - 1].compareTo(objs[j]) == -1) {
                    Comparable temp = objs[j];
                    objs[j] = objs[j - 1];
                    objs[j - 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts integer array by descending order.
     *
     * @param           values - integer array
     */
    public static void desc(int[] values) {
        if (values == null || values.length == 0) {
            return;
        }
        int len = values.length;
        for (int i = 0; i < len; i++) {
            for (int j = 1; j < len - i; j++) {
                if (values[j - 1] < values[j]) {
                    int temp = values[j];
                    values[j] = values[j - 1];
                    values[j - 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts long array by descending order.
     *
     * @param           values - long array
     */
    public static void desc(long[] values) {
        if (values == null || values.length == 0) {
            return;
        }
        int len = values.length;
        for (int i = 0; i < len; i++) {
            for (int j = 1; j < len - i; j++) {
                if (values[j - 1] < values[j]) {
                    long temp = values[j];
                    values[j] = values[j - 1];
                    values[j - 1] = temp;
                }
            }
        }
    }

    private Sorting() {}
}
