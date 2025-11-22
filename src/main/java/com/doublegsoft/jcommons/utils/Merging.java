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

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Merging is a tool to merge set objects.
 * 
 * @author <a href="mailto:guo.guo.gan@gmail.com">Christian Gann</a>
 * 
 * @since 1.0
 * 
 * @version 0.0.1 - Created Merging on 2011-11-19.
 */
public class Merging {

    /**
     * Merges two {@link List} objects.
     * 
     * @param <T>
     *            any type
     * 
     * @param original
     *            original list
     * 
     * @param another
     *            another list
     * 
     * @return merged set
     */
    public static <T> Set<T> merge(final List<T> original,
            final List<T> another) {
        HashSet<T> retVal = new HashSet<>();
        if (original != null && original.size() > 0) {
            for (T t : original) {
                if (!retVal.contains(t)) {
                    retVal.add(t);
                }
            }
        }
        if (another == null || another.isEmpty()) {
            return Collections.unmodifiableSet(retVal);
        } else {
            if (retVal.isEmpty()) {
                for (T t : another) {
                    if (!retVal.contains(t)) {
                        retVal.add(t);
                    }
                }
                return Collections.unmodifiableSet(retVal);
            }
        }
        for (T a : another) {
            if (!retVal.contains(a)) {
                retVal.add(a);
            }
        }
        return Collections.unmodifiableSet(retVal);
    }

    /**
     * Merges two {@link Set} objects.
     * 
     * @param <T>
     *            any type
     * 
     * @param original
     *            original set
     * 
     * @param another
     *            another set
     * 
     * @return merged set
     */
    public static <T> Set<T> merge(final Set<T> original,
            final Set<T> another) {
        HashSet<T> retVal = new HashSet<>();
        if (original != null && original.size() > 0) {
            for (T t : original) {
                if (!retVal.contains(t)) {
                    retVal.add(t);
                }
            }
        }
        if (another == null || another.isEmpty()) {
            return Collections.unmodifiableSet(retVal);
        } else {
            if (retVal.isEmpty()) {
                for (T t : another) {
                    if (!retVal.contains(t)) {
                        retVal.add(t);
                    }
                }
                return Collections.unmodifiableSet(retVal);
            }
        }
        for (T a : another) {
            if (!retVal.contains(a)) {
                retVal.add(a);
            }
        }
        return Collections.unmodifiableSet(retVal);
    }

    /**
     * hide this api.
     */
    private Merging() {

    }

}
